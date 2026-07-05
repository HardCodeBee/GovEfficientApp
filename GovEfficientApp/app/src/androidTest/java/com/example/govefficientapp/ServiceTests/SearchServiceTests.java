
package com.example.govefficientapp.ServiceTests;

import com.example.govefficientapp.Service.SearchService;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.Assert.*;

/**
 * JUnit 4 tests for SearchService.
 * Validates query formatting and delegations to the underlying SearchEngine.
 *
 * @author Shengjie Liu
 */
public class SearchServiceTests {

    /**
     * Stub SearchEngine to capture search requests and updates.
     */
    private static class StubSearchEngine extends SearchEngine {
        final List<String> queries = new ArrayList<>();
        final List<MaintenanceReport> updates = new ArrayList<>();

        StubSearchEngine() {
            super(new HashMap<>());
        }

        @Override
        public List<MaintenanceReport> search(String userInput) {
            queries.add(userInput);
            return List.of();
        }

        @Override
        public void updateSearchTree(MaintenanceReport r) {
            updates.add(r);
        }
    }

    private StubSearchEngine stub;
    private SearchService service;

    /**
     * Prepare SearchService with a stub search engine before each test.
     */
    @Before
    public void setUp() {
        stub = new StubSearchEngine();
        service = new SearchService(stub);
    }

    /**
     * Ensures updateTree() delegates the maintenance report update to the engine.
     */
    @Test
    public void updateTree_delegatesToEngine() {
        service.updateTree(null);
        assertEquals(1, stub.updates.size());
        assertNull(stub.updates.get(0));
    }

    /**
     * Verifies searchByDate() constructs the correct query string.
     */
    @Test
    public void searchByDate_buildsCorrectQuery() {
        SearchService.searchByDate("2025-05-14");
        assertEquals("date=2025-05-14", lastQuery());
    }

    /**
     * Verifies searchByIssueType() constructs the correct query string.
     */
    @Test
    public void searchByIssueType_buildsCorrectQuery() {
        SearchService.searchByIssueType("POTHOLE");
        assertEquals("issuetype=POTHOLE", lastQuery());
    }

    /**
     * Verifies searchByLatitude() constructs the correct query string.
     */
    @Test
    public void searchByLatitude_buildsCorrectQuery() {
        SearchService.searchByLatitude(50);
        assertEquals("latitude=50", lastQuery());
    }

    /**
     * Verifies searchByLongitude() constructs the correct query string.
     */
    @Test
    public void searchByLongitude_buildsCorrectQuery() {
        SearchService.searchByLongitude(120);
        assertEquals("longitude=120", lastQuery());
    }

    /**
     * Ensures searchReports() passes the raw query string through.
     */
    @Test
    public void searchReports_passesThroughVerbatim() {
        String q = "date=2025-05-14 issuetype=POTHOLE";
        SearchService.searchReports(q);
        assertEquals(q, lastQuery());
    }

    /**
     * Helper to retrieve the last search query from the stub engine.
     */
    private String lastQuery() {
        assertFalse("SearchEngine.search() was not called", stub.queries.isEmpty());
        return stub.queries.get(stub.queries.size() - 1);
    }
}
