package com.example.govefficientapp;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Unit tests for SearchEngine to verify:
 * - Filtering by date (exact date, year, financial year)
 * - Filtering by issue type
 * - Filtering by latitude and longitude ranges
 * - Combined filters (date + issueType, latitude + issueType, issueType + longitude)
 * - Empty query returns all reports
 * - No-match queries return empty result
 * - updateSearchTree correctly adds a new report to the index
 *
 * @author Shengjie Liu
 */
public class SearchEngineTest {

    private SearchEngine engine;
    private MaintenanceReport r1, r2, r3, r4;

    /**
     * Set up the SearchEngine with four sample MaintenanceReport instances
     * and rebuild the index before each test.
     */
    @Before
    public void setUp() {
        // Create four sample reports with different dates, types, and coordinates
        r1 = new MaintenanceReport(1, 10, IssueType.ROAD_DAMAGE, "desc1",
                LocalDateTime.of(2025, 1, 1, 12, 0),
                ReportStatus.SUBMITTED, 50.0, 100.0);
        r2 = new MaintenanceReport(2, 11, IssueType.FACILITY_DAMAGE, "desc2",
                LocalDateTime.of(2025, 1, 1, 9, 30),
                ReportStatus.SUBMITTED, 52.5, 98.0);
        r3 = new MaintenanceReport(3, 12, IssueType.LIGHTS_ISSUE, "desc3",
                LocalDateTime.of(2025, 2, 15, 14, 45),
                ReportStatus.SUBMITTED, 10.0, 200.0);
        r4 = new MaintenanceReport(4, 13, IssueType.OTHER, "desc4",
                LocalDateTime.of(2024, 12, 31, 23, 59),
                ReportStatus.SUBMITTED, 49.0, 105.0);

        // Populate the in-memory database
        HashMap<Integer, MaintenanceReport> db = new HashMap<>();
        db.put(r1.getReportId(), r1);
        db.put(r2.getReportId(), r2);
        db.put(r3.getReportId(), r3);
        db.put(r4.getReportId(), r4);

        // Initialize SearchEngine and build its index
        engine = new SearchEngine(db);
        engine.buildIndex();
    }

    /**
     * Verify that searching by an exact date string returns only
     * the report matching that date.
     */
    @Test
    public void testSearchByExactDate() {
        List<MaintenanceReport> result = engine.search("date=2025-2-15");
        assertEquals(1, result.size());
        assertTrue(result.contains(r3));
    }

    /**
     * Verify that searching by a date (without time) returns all
     * reports from that calendar date.
     */
    @Test
    public void testSearchByDate() {
        List<MaintenanceReport> result = engine.search("date=2025-1-1");
        assertEquals(2, result.size());
        assertTrue(result.contains(r1));
        assertTrue(result.contains(r2));
    }

    /**
     * Verify that searching by a financial year (e.g., "2024")
     * returns reports from any date within that year.
     */
    @Test
    public void testSearchByFinancialYear2024() {
        List<MaintenanceReport> result = engine.search("date=2024");
        assertEquals(1, result.size());
        assertTrue(result.contains(r4));
    }

    /**
     * Verify that searching by issueType filters reports correctly.
     */
    @Test
    public void testSearchByIssueType() {
        List<MaintenanceReport> result = engine.search("issuetype=FACILITY_DAMAGE");
        assertEquals(1, result.size());
        assertEquals(r2, result.get(0));
    }

    /**
     * Verify that searching by latitude center value returns all
     * reports within ±5 degrees of that latitude.
     */
    @Test
    public void testSearchByLatitudeRange() {
        List<MaintenanceReport> result = engine.search("latitude=50");
        assertEquals(3, result.size());
        assertTrue(result.contains(r1));
        assertTrue(result.contains(r2));
        assertTrue(result.contains(r4));
    }

    /**
     * Verify that searching by latitude lower bound only includes
     * reports whose latitude falls within the calculated range.
     */
    @Test
    public void testSearchByLatitudeLowerBound() {
        // Center=45 => range [40,50], should include r1 (50) and r4 (49)
        List<MaintenanceReport> result = engine.search("latitude=45");
        assertEquals(2, result.size());
        assertTrue(result.contains(r1));
        assertTrue(result.contains(r4));
    }

    /**
     * Verify that searching by longitude center value returns all
     * reports within ±5 degrees of that longitude.
     */
    @Test
    public void testSearchByLongitudeRange() {
        // Center=100 => range [95,105], should include r1 (100), r2 (98), r4 (105)
        List<MaintenanceReport> result = engine.search("longitude=100");
        assertEquals(3, result.size());
        assertTrue(result.contains(r1));
        assertTrue(result.contains(r2));
        assertTrue(result.contains(r4));
    }

    /**
     * Verify that an empty query string returns all reports in the index.
     */
    @Test
    public void testEmptyQueryReturnsAll() {
        List<MaintenanceReport> result = engine.search("");
        assertEquals(4, result.size());
        assertTrue(result.contains(r1));
        assertTrue(result.contains(r2));
        assertTrue(result.contains(r3));
        assertTrue(result.contains(r4));
    }

    /**
     * Verify that a query with no matching filters returns an empty list.
     */
    @Test
    public void testNoMatchReturnsEmpty() {
        List<MaintenanceReport> result = engine.search("date=1999-1-1");
        assertTrue(result.isEmpty());
    }

    /**
     * Verify that combined filters (date + issueType) correctly
     * narrow down the results.
     */
    @Test
    public void testCombinedDateAndIssueType() {
        List<MaintenanceReport> result = engine.search("date=2025-1-1 issuetype=ROAD_DAMAGE");
        assertEquals(1, result.size());
        assertTrue(result.contains(r1));
    }

    /**
     * Verify that combined filters (latitude + issueType) correctly
     * narrow down the results.
     */
    @Test
    public void testCombinedLatitudeAndIssueType() {
        List<MaintenanceReport> result = engine.search("latitude=50 issuetype=ROAD_DAMAGE");
        assertEquals(1, result.size());
        assertTrue(result.contains(r1));
    }

    /**
     * Verify that combined filters (issueType + longitude) correctly
     * narrow down the results.
     */
    @Test
    public void testCombinedIssueTypeAndLongitude() {
        List<MaintenanceReport> result = engine.search("issuetype=LIGHTS_ISSUE longitude=200");
        assertEquals(1, result.size());
        assertTrue(result.contains(r3));
    }

    /**
     * Verify that updating the search tree with a new report
     * makes it immediately queryable.
     */
    @Test
    public void testUpdateSearchTreeAddsReport() {
        MaintenanceReport r5 = new MaintenanceReport(5, 14, IssueType.ROAD_DAMAGE, "desc5",
                LocalDateTime.of(2025, 3, 3, 10, 0),
                ReportStatus.SUBMITTED, 60.0, 110.0);
        engine.updateSearchTree(r5);

        List<MaintenanceReport> result = engine.search("issuetype=ROAD_DAMAGE");
        assertTrue(result.contains(r5));
    }
}
