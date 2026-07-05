package com.example.govefficientapp;

import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.SearchEngine.SearchTokenizer;

/**
 * Unit tests for SearchTokenizer to verify tokenization of input strings into
 * appropriate token types and terms, including handling of dates, keywords,
 * words, and invalid characters.
 *
 * <p>Test scenarios include:
 * <ul>
 *   <li>Mixed case keywords and whitespace normalization</li>
 *   <li>Case-insensitive issueType keyword parsing</li>
 *   <li>Scanning various date formats</li>
 *   <li>Negative number token recognition</li>
 *   <li>Compound tokens with words and special characters</li>
 *   <li>Handling of underscore and alphanumeric words</li>
 *   <li>Digit-only inputs as word tokens</li>
 *   <li>Composite token sequences with multiple clauses</li>
 *   <li>Whitespace-only input behavior</li>
 *   <li>Exception throwing on illegal characters and invalid hyphens</li>
 * </ul>
 *
 * @author Shengjie Liu
 */
public class SearchTokenizerTest {

    /**
     * Verify that mixed-case keywords and surrounding spaces are normalized
     * and produce the expected sequence of tokens: ISSUE_KEYWORD, EQUALS,
     * DATE, then EOF.
     */
    @Test
    public void testMixedCaseKeywordsAndSpaces() {
        SearchTokenizer tz = new SearchTokenizer("  DaTe = 2023-7-12  ");
        assertEquals(SearchTokenizer.Token.Type.ISSUE_KEYWORD, tz.current().getType());
        assertEquals("date", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EQUALS, tz.current().getType());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.DATE, tz.current().getType());
        assertEquals("2023-7-12", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify that the 'issuetype' keyword is matched case-insensitively
     * and produces an ISSUE_KEYWORD token followed by an uppercase WORD token.
     */
    @Test
    public void testMixedCaseIssueType() {
        SearchTokenizer tz = new SearchTokenizer("IsSuEtYpE=ROAD_CLOSURE");
        assertEquals(SearchTokenizer.Token.Type.ISSUE_KEYWORD, tz.current().getType());
        assertEquals("issuetype", tz.current().getTerm());
        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EQUALS, tz.current().getType());
        tz.next();
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("ROAD_CLOSURE", tz.current().getTerm());
    }

    /**
     * Verify that different valid date string formats (zero-padded and non-padded)
     * are recognized as DATE tokens with correct term values.
     */
    @Test
    public void testScanVariousDateFormats() {
        SearchTokenizer tz1 = new SearchTokenizer("2021-12-31");
        assertEquals(SearchTokenizer.Token.Type.DATE, tz1.current().getType());
        assertEquals("2021-12-31", tz1.current().getTerm());

        SearchTokenizer tz2 = new SearchTokenizer("2021-1-31");
        assertEquals(SearchTokenizer.Token.Type.DATE, tz2.current().getType());
        assertEquals("2021-1-31", tz2.current().getTerm());
    }

    /**
     * Verify that a standalone negative number is treated as a WORD token
     * containing the entire negative literal.
     */
    @Test
    public void testMinusNumberToken() {
        SearchTokenizer tz = new SearchTokenizer("-123");
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("-123", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify that a negative number followed immediately by letters splits into
     * a WORD token for the negative number and a separate WORD token for the letters.
     */
    @Test
    public void testMinusNumberFollowedByWord() {
        SearchTokenizer tz = new SearchTokenizer("-5abc");
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("-5", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("abc", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify that tokens beginning with an underscore or containing alphanumeric
     * characters are recognized as WORD tokens.
     */
    @Test
    public void testUnderscoreAndAlphanumericWords() {
        SearchTokenizer tz = new SearchTokenizer("_abc123 XYZ");
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("_abc123", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("XYZ", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify that a continuous sequence of digits is treated as a single WORD token
     * rather than a DATE token when no hyphens are present.
     */
    @Test
    public void testDigitOnlyWord() {
        SearchTokenizer tz = new SearchTokenizer("20210501");
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("20210501", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify correct token sequence for composite input containing multiple clauses,
     * including mixed keywords, equals signs, dates, words, and extra tokens.
     */
    @Test
    public void testCompositeTokens() {
        String input = "issuetype = pothole date=2021-12-31 extra_token";
        SearchTokenizer tz = new SearchTokenizer(input);

        assertEquals(SearchTokenizer.Token.Type.ISSUE_KEYWORD, tz.current().getType());
        assertEquals("issuetype", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EQUALS, tz.current().getType());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("pothole", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.ISSUE_KEYWORD, tz.current().getType());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.EQUALS, tz.current().getType());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.DATE, tz.current().getType());
        assertEquals("2021-12-31", tz.current().getTerm());

        tz.next();
        assertEquals(SearchTokenizer.Token.Type.WORD, tz.current().getType());
        assertEquals("extra_token", tz.current().getTerm());

        tz.next();
        assertFalse(tz.hasNext());
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
    }

    /**
     * Verify that an input string containing only whitespace produces an EOF token
     * and reports no further tokens.
     */
    @Test
    public void testWhitespaceOnly() {
        SearchTokenizer tz = new SearchTokenizer("   ");
        assertEquals(SearchTokenizer.Token.Type.EOF, tz.current().getType());
        assertFalse(tz.hasNext());
    }

    /**
     * Expect an IllegalArgumentException when initializing with a string
     * containing illegal characters.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIllegalCharacterThrows() {
        new SearchTokenizer("@");
    }

    /**
     * Expect an IllegalArgumentException when encountering a hyphen
     * that cannot be part of a valid number token.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testIllegalHyphenNotNumberThrows() {
        SearchTokenizer tz = new SearchTokenizer("word-date");
        tz.next();
    }
}
