package com.example.govefficientapp;

import com.example.govefficientapp.Model.SearchEngine.SearchParser;
import com.example.govefficientapp.Model.SearchEngine.SearchTokenizer;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;

import org.junit.Test;
import java.time.LocalDate;

import static org.junit.Assert.*;

/**
 * Unit tests for SearchParser to verify correct interpretation of query clauses.
 *
 * <p>Tests cover:
 * <ul>
 *   <li>Parsing full dates</li>
 *   <li>Parsing year-only dates with appropriate flags</li>
 *   <li>Handling invalid date formats gracefully</li>
 *   <li>Whitespace tolerance in clauses</li>
 *   <li>Parsing negative longitude values</li>
 *   <li>Case-insensitive parsing of issue types</li>
 *   <li>Skipping unknown tokens without disrupting parsing</li>
 *   <li>Throwing exceptions on missing equals or duplicate clauses</li>
 *   <li>Combining year-only date clauses with other filters</li>
 * </ul>
 *
 * @author Shengjie Liu
 */
public class SearchParserTest {

    /**
     * Verify that a full date string (YYYY-M-D) is parsed into the correct LocalDate,
     * and that the yearOnly flag remains false.
     */
    @Test
    public void testParseDateOnly() {
        SearchParser parser = new SearchParser(new SearchTokenizer("date=2025-5-4"));
        SearchParser.Query q = parser.parse();
        assertEquals("Full-date should parse correctly", LocalDate.of(2025, 5, 4), q.date);
        assertFalse("yearOnly should be false for full-date", q.yearOnly);
        assertNull(q.issueType);
        assertNull(q.latitude);
        assertNull(q.longitude);
    }

    /**
     * Verify that a year-only clause (YYYY) defaults to January 1st of that year
     * and sets the yearOnly flag to true.
     */
    @Test
    public void testParseYearOnly() {
        SearchParser parser = new SearchParser(new SearchTokenizer("date=2025"));
        SearchParser.Query q = parser.parse();
        assertEquals("Year-only should default to Jan 1", LocalDate.of(2025, 1, 1), q.date);
        assertTrue("yearOnly flag should be true for 4-digit year", q.yearOnly);
    }

    /**
     * Verify that invalid full-date strings result in a null date
     * and leave the yearOnly flag as false.
     */
    @Test
    public void testInvalidFullDateHandled() {
        SearchParser parser = new SearchParser(new SearchTokenizer("date=2025-13-01"));
        SearchParser.Query q = parser.parse();
        assertNull("Invalid full-date should result in null date", q.date);
        assertFalse("yearOnly should remain false when parsing fails", q.yearOnly);
    }

    /**
     * Verify that clauses with surrounding whitespace and line breaks
     * are normalized and parsed correctly.
     */
    @Test
    public void testParseWhitespaceClauses() {
        SearchParser parser = new SearchParser(new SearchTokenizer("  latitude = -45  \t\ndate = 2020-7-3 \n  "));
        SearchParser.Query q = parser.parse();
        assertEquals("Latitude with whitespace should parse", Integer.valueOf(-45), q.latitude);
        assertEquals("Date with whitespace should normalize and parse", LocalDate.of(2020, 7, 3), q.date);
    }

    /**
     * Verify that a negative longitude value is parsed correctly
     * and does not affect the yearOnly flag.
     */
    @Test
    public void testParseNegativeLongitude() {
        SearchParser parser = new SearchParser(new SearchTokenizer("longitude=-120"));
        SearchParser.Query q = parser.parse();
        assertEquals("Negative longitude should parse correctly", Integer.valueOf(-120), q.longitude);
        assertFalse("yearOnly should be false when parsing only longitude", q.yearOnly);
    }

    /**
     * Verify that issueType values are parsed case-insensitively
     * and mapped to the correct enum constant.
     */
    @Test
    public void testCaseInsensitiveIssueType() {
        SearchParser parser = new SearchParser(new SearchTokenizer("issuetype = water_issue"));
        SearchParser.Query q = parser.parse();
        assertEquals("IssueType should be parsed case-insensitively", IssueType.WATER_ISSUE, q.issueType);
    }

    /**
     * Verify that unrecognized tokens without an '=' are skipped
     * and do not populate any query fields.
     */
    @Test
    public void testSkipUnknownWordWithoutEquals() {
        SearchParser parser = new SearchParser(new SearchTokenizer("foo bar baz"));
        SearchParser.Query q = parser.parse();
        assertNull(q.date);
        assertNull(q.issueType);
        assertNull(q.latitude);
        assertNull(q.longitude);
    }

    /**
     * Expect an IllegalArgumentException when a clause is missing the '=' delimiter.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testMissingEqualsThrows() {
        SearchParser parser = new SearchParser(new SearchTokenizer("latitude 120"));
        parser.parse();
    }

    /**
     * Expect an IllegalArgumentException when the issueType clause appears twice.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateIssueTypeThrows() {
        SearchParser parser = new SearchParser(new SearchTokenizer("issuetype=LIGHTS_ISSUE issuetype=WATER_ISSUE"));
        parser.parse();
    }

    /**
     * Expect an IllegalArgumentException when the latitude clause appears twice.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateLatitudeThrows() {
        SearchParser parser = new SearchParser(new SearchTokenizer("latitude=10 latitude=20"));
        parser.parse();
    }

    /**
     * Expect an IllegalArgumentException when the longitude clause appears twice.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateLongitudeThrows() {
        SearchParser parser = new SearchParser(new SearchTokenizer("longitude=10 longitude=20"));
        parser.parse();
    }

    /**
     * Verify that combining a year-only date clause with other filters
     * correctly sets all fields and the yearOnly flag.
     */
    @Test
    public void testParseYearOnlyWithOtherFields() {
        String input = "issuetype=WATER_ISSUE latitude=5 date=2020";
        SearchParser parser = new SearchParser(new SearchTokenizer(input));
        SearchParser.Query q = parser.parse();
        assertEquals(IssueType.WATER_ISSUE, q.issueType);
        assertEquals(Integer.valueOf(5), q.latitude);
        assertEquals(LocalDate.of(2020, 1, 1), q.date);
        assertTrue("yearOnly flag should be true when year-only date appears among other fields", q.yearOnly);
    }
}
