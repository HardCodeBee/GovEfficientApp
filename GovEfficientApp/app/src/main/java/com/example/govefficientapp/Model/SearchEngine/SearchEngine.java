package com.example.govefficientapp.Model.SearchEngine;

import android.content.Context;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAO;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Utils.RBTreeMap;
import java.util.*;
import java.time.LocalDate;

/**
 * Centralised full‑text & structured <em>search engine</em> for the
 * <strong>GovEfficientApp</strong>.  It pre‑indexes every {@link MaintenanceReport}
 * into four separate structures so that subsequent queries run in <code>O(log n)</code>
 * time for each individual predicate and in at most <code>O(k)</code> for the final
 * set intersection, where <code>k</code> is the number of candidate reports.
 * <p>
 * Supported predicates (see {@link SearchParser}):
 * <ul>
 *   <li><code>date</code> – exact date or whole year</li>
 *   <li><code>issuetype</code> – one of the {@link IssueType} enum constants</li>
 *   <li><code>latitude</code> / <code>longitude</code> – centre coordinate (±5° window)</li>
 * </ul>
 *
 * @author Shengjie Liu
 */
public class SearchEngine {
    /* ======================== Indexes ======================== */

    /** Balanced‑tree index mapping <strong>latitude</strong> to reports that fall on
     *  the same parallel.  Using an {@code RBTreeMap} allows efficient range
     *  queries (firstGreaterOrEqual / successor) when users supply a latitude
     *  window. */
    private final RBTreeMap<Double, List<MaintenanceReport>> latTree = new RBTreeMap<>();

    /** Companion index for <strong>longitude</strong>. */
    private final RBTreeMap<Double, List<MaintenanceReport>> lonTree = new RBTreeMap<>();

    /** Direct map from <strong>submit date</strong> to all reports submitted on that
     *  day.  A <code>HashMap</code> is enough because look‑ups are exact. */
    private final Map<LocalDate, List<MaintenanceReport>> dateMap = new HashMap<>();

    /** Map from {@link IssueType} to reports of that type – again an exact hash
     *  lookup. */
    private final Map<IssueType, List<MaintenanceReport>> typeMap = new HashMap<>();

    /** Canonical storage of every report (<em>truth source</em>) so that we can
     *  always fall back to the complete set when intersecting results. */
    private final HashMap<Integer, MaintenanceReport> searchDataBase; // <reportID, reportObject>

    /* ======================== Construction ======================== */

    /**
     * Build a <code>SearchEngine</code> for an existing in‑memory database.  The
     * constructor immediately calls {@link #buildIndex()} so the instance is
     * ready for use straight away.
     */
    public SearchEngine(HashMap<Integer, MaintenanceReport> searchDataBase){
        this.searchDataBase = searchDataBase;
        buildIndex();
    }

    /**
     * Re‑construct every secondary index from {@link #searchDataBase}.  Call
     * this whenever the underlying dataset changes drastically – e.g. during a
     * full synchronisation with the backend.
     */
    public void buildIndex() {
        List<MaintenanceReport> allReports = new ArrayList<>(searchDataBase.values());
        // Clear stale data before we rebuild
        typeMap.clear();
        latTree.clear();
        lonTree.clear();
        dateMap.clear();

        // Populate fresh indexes
        for (var r : allReports) {
            LocalDate d = r.getSubmitTime().toLocalDate();
            dateMap.computeIfAbsent(d, k->new ArrayList<>()).add(r);

            typeMap.computeIfAbsent(r.getIssueType(), k->new ArrayList<>()).add(r);

            latTree.computeIfAbsent(r.getLatitude(),  k->new ArrayList<>()).add(r);
            lonTree.computeIfAbsent(r.getLongitude(), k->new ArrayList<>()).add(r);
        }
    }

    /**
     * Perform a multi‑criteria search.  The algorithm applies each predicate in
     * turn, intersecting the candidate set so that the running size only ever
     * shrinks.  That keeps memory proportional to the final output.
     *
     * @param userInput raw query string typed by the user
     * @return list of reports that satisfy <em>all</em> supplied predicates
     */
    public List<MaintenanceReport> search(String userInput) {
        var q = new SearchParser(new SearchTokenizer(userInput)).parse();
        // Start from all reports
        Set<MaintenanceReport> result = new HashSet<>(searchDataBase.values());

        /* -------- Date filter -------- */
        if (q.date != null) {
            List<MaintenanceReport> list = new ArrayList<>();
            if (q.yearOnly) {
                LocalDate start = q.date;                    // 1‑Jan of the year
                LocalDate end   = start.plusYears(1).minusDays(1); // 31‑Dec
                for (var entry : dateMap.entrySet()) {
                    LocalDate d = entry.getKey();
                    if (!d.isBefore(start) && !d.isAfter(end)) {
                        list.addAll(entry.getValue());
                    }
                }
            } else {
                list = dateMap.getOrDefault(q.date, List.of());
            }
            result.retainAll(list);
        }

        /* -------- Issue‑type filter -------- */
        if (q.issueType != null) {
            List<MaintenanceReport> list = typeMap.getOrDefault(q.issueType, List.of());
            result.retainAll(list);
        }

        /* -------- Latitude filter (±5° window) -------- */
        if (q.latitude != null) {
            double c = q.latitude, min = c - 5, max = c + 5;
            List<MaintenanceReport> byLat = new ArrayList<>();
            var node = latTree.firstGreaterOrEqual(min);
            while (node != null && node.key <= max) {
                byLat.addAll(node.value);
                node = latTree.successor(node);
            }
            result.retainAll(byLat);
        }

        /* -------- Longitude filter (±5° window) -------- */
        if (q.longitude != null) {
            double c = q.longitude, min = c - 5, max = c + 5;
            List<MaintenanceReport> byLon = new ArrayList<>();
            var node = lonTree.firstGreaterOrEqual(min);
            while (node != null && node.key <= max) {
                byLon.addAll(node.value);
                node = lonTree.successor(node);
            }
            result.retainAll(byLon);
        }

        return new ArrayList<>(result);
    }

    /**
     * Incrementally update all indexes when <strong>a single</strong> report is
     * added or modified.  This avoids the overhead of rebuilding the whole
     * structure.
     */
    public void updateSearchTree(MaintenanceReport maintenanceReport) {
        searchDataBase.put(maintenanceReport.getReportId(), maintenanceReport);
        LocalDate d = maintenanceReport.getSubmitTime().toLocalDate();

        dateMap.computeIfAbsent(d, k -> new ArrayList<>()).add(maintenanceReport);
        typeMap.computeIfAbsent(maintenanceReport.getIssueType(), k -> new ArrayList<>()).add(maintenanceReport);
        latTree.computeIfAbsent(maintenanceReport.getLatitude(),  k -> new ArrayList<>()).add(maintenanceReport);
        lonTree.computeIfAbsent(maintenanceReport.getLongitude(), k -> new ArrayList<>()).add(maintenanceReport);
    }
}
