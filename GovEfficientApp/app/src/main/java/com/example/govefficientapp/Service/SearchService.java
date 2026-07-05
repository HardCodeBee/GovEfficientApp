package com.example.govefficientapp.Service;

import android.content.Context;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAO;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Service layer for performing search operations on MaintenanceReport entities.
 * <p>
 * Delegates queries to an underlying SearchEngine, supporting updates to the search index
 * and parameterized search by various MaintenanceReport fields.
 * @author Shengjie Liu
 */
public class SearchService {
    /**
     * Underlying search engine instance used for indexing and querying reports.
     */
    private static SearchEngine searchEngine;

    /**
     * Constructs a SearchService with the given SearchEngine.
     *
     * @param searchEngine engine providing indexing and search functionality
     */
    public SearchService(SearchEngine searchEngine) {
        SearchService.searchEngine = searchEngine;
    }

    /**
     * Updates the search index to include or refresh the given maintenance report.
     * Should be called when reports are added or modified.
     *
     * @param maintenanceReport report to index or re-index
     */
    public void updateTree(MaintenanceReport maintenanceReport) {
        searchEngine.updateSearchTree(maintenanceReport);
    }

    /**
     * Searches indexed reports by exact date filter.
     *
     * @param yyyyMd date string in ISO format (e.g., "2025-05-13")
     * @return list of MaintenanceReport matching the given date
     */
    public static List<MaintenanceReport> searchByDate(String yyyyMd) {
        return searchEngine.search("date=" + yyyyMd);
    }

    /**
     * Searches indexed reports by issue type filter.
     *
     * @param enumName name of the IssueType enum value (e.g., "POTHOLE")
     * @return list of MaintenanceReport matching the given issue type
     */
    public static List<MaintenanceReport> searchByIssueType(String enumName) {
        return searchEngine.search("issuetype=" + enumName);
    }

    /**
     * Searches indexed reports by approximate latitude filter.
     *
     * @param center integer latitude to search around
     * @return list of MaintenanceReport matching the given latitude
     */
    public static List<MaintenanceReport> searchByLatitude(int center) {
        return searchEngine.search("latitude=" + center);
    }

    /**
     * Searches indexed reports by approximate longitude filter.
     *
     * @param center integer longitude to search around
     * @return list of MaintenanceReport matching the given longitude
     */
    public static List<MaintenanceReport> searchByLongitude(int center) {
        return searchEngine.search("longitude=" + center);
    }

    /**
     * Performs a generic search using a composed query string.
     * Query syntax: space-separated filters of the form "key=value" (e.g.,
     * "date=2025-05-13 issuetype=POTHOLE latitude=37 longitude=-122").
     *
     * @param query composed search query string
     * @return list of MaintenanceReport matching the query criteria
     */
    public static List<MaintenanceReport> searchReports(String query) {
        return searchEngine.search(query);
    }
}
