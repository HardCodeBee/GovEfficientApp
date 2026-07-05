
package com.example.govefficientapp.Model.SearchEngine;

import java.time.LocalDate;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.SearchEngine.SearchTokenizer.Token;

/**
 * <query>      ::= <ws> <clause> <ws>
 *
 * <clause>     ::= <date-clause>
 *                | <issuetype-clause>
 *                | <latitude-clause>
 *                | <longitude-clause>
 *
 * <date-clause>      ::= "date" <ws> "=" <ws> <date-value>
 * <issuetype-clause> ::= "issuetype" <ws> "=" <ws> <IDENT>
 * <latitude-clause>  ::= "latitude" <ws> "=" <ws> <number>
 * <longitude-clause> ::= "longitude" <ws> "=" <ws> <number>
 *
 * <date-value> ::= <year>        return the full year result if there are only year but no month and day
 *                | <full-date>
 *
 * <full-date>  ::= <year> "-" <month> "-" <day>
 *
 * <year>       ::= <digit><digit><digit><digit>
 * <month>      ::= <digit> | <digit><digit>
 * <day>        ::= <digit> | <digit><digit>
 *
 * <number>     ::= [ "-" ] <digit> ( <digit> )*
 *
 * <IDENT>      ::= <letter> ( <letter> | <digit> | "_" )*
 *
 * <ws>         ::= ( " " | "\t" | "\r" | "\n" )*  any white space
 *
 * <digit>      ::= "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9" any number
 * <letter>     ::= "A" | … | "Z" | "a" | … | "z"   any letter
 *
 *
 * @author Shengjie Liu
 */

public class SearchParser {

    /**
     * Value object holding the <em>semantically‑parsed</em> representation of a
     * user query.  All fields are {@code public final} for brevity and because
     * the object is immutable.
     */
    public static class Query {
        /** Date predicate; <code>null</code> means ‘not specified’. */
        public final LocalDate date;
        /** {@link IssueType} predicate. */
        public final IssueType issueType;
        /** Centre latitude if specified. */
        public final Integer latitude;
        /** Centre longitude if specified. */
        public final Integer longitude;
        /** <code>true</code> if the original date was only a 4‑digit year. */
        public final boolean yearOnly;

        public Query(LocalDate d, IssueType it, Integer lat, Integer lon, boolean yearOnly) {
            this.date      = d;
            this.issueType = it;
            this.latitude  = lat;
            this.longitude = lon;
            this.yearOnly  = yearOnly;
        }
    }

    /* ============== Implementation ============== */

    private final SearchTokenizer tokenizer;

    public SearchParser(SearchTokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    /**
     * Main entry point – performs a single pass through the token stream and
     * extracts at most one value for each supported field.  Duplicate fields
     * result in an {@link IllegalArgumentException} so that the UI can surface
     * a meaningful error to the user.
     */
    public Query parse() {
        LocalDate date       = null;
        IssueType issueType  = null;
        Integer   latitude   = null;
        Integer   longitude  = null;
        boolean   yearOnly   = false;

        while (tokenizer.hasNext()) {
            Token tk = tokenizer.current();

            if (tk.getType() == Token.Type.ISSUE_KEYWORD) {
                // Recognised keywords: date, issuetype, latitude, longitude
                String field = tk.getTerm();
                tokenizer.next();                   // consume keyword
                require(Token.Type.EQUALS);          // must be followed by '='
                tokenizer.next();                   // consume '='
                String val = tokenizer.current().getTerm();

                switch (field) {
                    case "date":
                        if (date != null) error("Multiple date");
                        /* If the user typed only a 4‑digit year we treat the
                         * query as the whole year.  Otherwise we expect a full
                         * ISO‑8601 date (yyyy‑MM‑dd). */
                        if (val.matches("\\d{4}")) {
                            date = LocalDate.of(Integer.parseInt(val), 1, 1);
                            yearOnly = true;
                        } else {
                            try {
                                date = LocalDate.parse(normalizeDate(val));
                            } catch (RuntimeException r) {
                                date = null; // Will be caught later during search
                            }
                        }
                        break;
                    case "issuetype":
                        if (issueType != null) error("Multiple issuetype");
                        issueType = IssueType.valueOf(val.trim().toUpperCase());
                        break;
                    case "latitude":
                        if (latitude != null) error("Multiple latitude");
                        latitude = Integer.valueOf(val);
                        break;
                    case "longitude":
                        if (longitude != null) error("Multiple longitude");
                        longitude = Integer.valueOf(val);
                        break;
                    default:
                        // Should never happen because the tokenizer clasifies only known keywords
                        error("Unknown keyword: " + field);
                }
                tokenizer.next(); // Move past the value token

            } else if (tk.getType() == Token.Type.WORD) {
                // Detect unknown field pattern: WORD '=' something
                String unknown = tk.getTerm();
                tokenizer.next();
                if (tokenizer.current().getType() == Token.Type.EQUALS) {
                    error("Unknown field: " + unknown);
                }
                // Otherwise ignore stray word
            } else {
                // Skip tokens like DATE literals without keywords, or stray EQUALS
                tokenizer.next();
            }
        }
        return new Query(date, issueType, latitude, longitude, yearOnly);
    }

    /* ============== Helper utilities ============== */

    private void require(Token.Type t) {
        if (tokenizer.current().getType() != t) {
            error("Expected " + t + " but got " + tokenizer.current().getType());
        }
    }

    private void error(String msg) {
        throw new IllegalArgumentException("[Parser] " + msg);
    }


    private String normalizeDate(String raw) {
        String[] parts = raw.split("-");
        if (parts.length != 3) {
            throw new RuntimeException("The date is invalid");
        }
        String year = parts[0];
        String month = parts[1].length() == 1 ? "0" + parts[1] : parts[1];
        String day   = parts[2].length() == 1 ? "0" + parts[2] : parts[2];
        return year + "-" + month + "-" + day;
    }
}