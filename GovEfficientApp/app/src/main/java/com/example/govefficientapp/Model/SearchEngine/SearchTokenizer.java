package com.example.govefficientapp.Model.SearchEngine;

/**
 * Lightweight <em>single‑pass</em> tokenizer that converts a raw query string
 * into a stream of {@link Token} objects to be consumed by {@link SearchParser}.
 * It recognises four fixed keywords (<code>date</code>, <code>issuetype</code>,
 * <code>latitude</code>, <code>longitude</code>) plus generic identifiers,
 * numeric literals, ISO‑8601 dates and the equals sign.
 * <p>
 * The implementation purposefully keeps <strong>no look‑ahead buffer</strong> –
 * {@link #next()} mutates a single <em>current</em> field which the parser can
 * poll via {@link #current()} and {@link #hasNext()}.
 *
 * @author Shengjie Liu
 */
public class SearchTokenizer {
    /* ======================== State ======================== */
    private final String input;   // Raw user input
    private int index = 0;        // Current cursor position
    private Token current;        // Last generated token

    public SearchTokenizer(String raw) {
        input = raw;
        next(); // Prime the first token
    }

    /* ---------------- Token accessors ---------------- */
    public Token current()  { return current; }
    public boolean hasNext() { return current.type != Token.Type.EOF; }

    /* ---------------- Lexer core ---------------- */
    /**
     * Advance <code>current</code> to the next token in the stream.
     * The method is intentionally verbose – each <code>return</code>
     * statement marks a successful recognition branch which improves
     * comprehensibility when debugging.
     */
    public void next() {
        skipSpace();
        if (index >= input.length()) {
            current = new Token(Token.Type.EOF, "");
            return;
        }

        /* ---- Fixed keywords (case‑insensitive) ---- */
        if (matchesIgnoreCase("date"))       { current = new Token(Token.Type.ISSUE_KEYWORD, "date");       index += 4; return; }
        if (matchesIgnoreCase("issuetype"))  { current = new Token(Token.Type.ISSUE_KEYWORD, "issuetype");  index += 9; return; }
        if (matchesIgnoreCase("latitude"))   { current = new Token(Token.Type.ISSUE_KEYWORD, "latitude");   index += 8; return; }
        if (matchesIgnoreCase("longitude"))  { current = new Token(Token.Type.ISSUE_KEYWORD, "longitude");  index += 9; return; }

        char c = input.charAt(index);

        /* ---- Single‑character tokens ---- */
        if (c == '=') {
            current = new Token(Token.Type.EQUALS, "=");
            index++;
            return;
        }

        /* ---- Signed integer literal (e.g. -34) ---- */
        if (c == '-' && index + 1 < input.length() && isDigit(input.charAt(index + 1))) {
            int start = index;
            index++; // consume '-'
            while (index < input.length() && isDigit(input.charAt(index))) {
                index++;
            }
            String lit = input.substring(start, index);
            current = new Token(Token.Type.WORD, lit);
            return;
        }

        /* ---- Identifier or positive number ---- */
        if (isLetter(c) || c == '_') {
            int start = index;
            while (index < input.length()) {
                char ch = input.charAt(index);
                if (isLetter(ch) || isDigit(ch) || ch == '_') index++; else break;
            }
            current = new Token(Token.Type.WORD, input.substring(start, index));
            return;
        }

        /* ---- ISO‑8601 date literal (yyyy‑M‑d or yyyy‑MM‑dd) ---- */
        if (looksLikeDate(index)) {
            int end = scanDateEnd(index);
            String literal = input.substring(index, end);
            current = new Token(Token.Type.DATE, literal);
            index = end;
            return;
        }

        /* ---- Fallback: generic word (letters / digits / _) ---- */
        if (isLetter(c) || isDigit(c) || c == '_') {
            int start = index;
            while (index < input.length()) {
                char ch = input.charAt(index);
                if (isLetter(ch) || isDigit(ch) || ch == '_') index++; else break;
            }
            current = new Token(Token.Type.WORD, input.substring(start, index));
            return;
        }

        /* ---- Unknown character ---- */
        throw new IllegalArgumentException("[Tokenizer] illegal character '" + c + "' at " + index);
    }

    /* ---------------- Helper methods ---------------- */
    private void skipSpace() {
        while (index < input.length() && Character.isWhitespace(input.charAt(index))) {
            index++;
        }
    }

    /** Case‑insensitive match starting at the current cursor. */
    private boolean matchesIgnoreCase(String kw) {
        if (index + kw.length() > input.length()) return false;
        for (int i = 0; i < kw.length(); i++) {
            if (Character.toLowerCase(input.charAt(index + i)) != Character.toLowerCase(kw.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* ---- Date literal detection helpers ---- */
    private boolean looksLikeDate(int pos) {
        int i = pos, n = input.length();

        // yyyy
        for (int k = 0; k < 4; k++) { if (i >= n || !isDigit(input.charAt(i))) return false; i++; }
        if (i >= n || input.charAt(i) != '-') return false; i++;          // –

        // M or MM
        if (i >= n || !isDigit(input.charAt(i))) return false; i++;
        if (i < n && isDigit(input.charAt(i))) i++;                      // optional 2nd digit
        if (i >= n || input.charAt(i) != '-') return false; i++;          // –

        // d or dd
        if (i >= n || !isDigit(input.charAt(i))) return false; i++;
        if (i < n && isDigit(input.charAt(i))) i++;
        return true;
    }

    /** Returns the exclusive end index of the date literal starting at {@code pos}. */
    private int scanDateEnd(int pos) {
        int i = pos + 5; // yyyy-

        // month (1 or 2 digits)
        if (i + 1 < input.length() && isDigit(input.charAt(i + 1))) { i += 3; } else { i += 2; }

        // day (1 or 2 digits)
        if (i + 1 < input.length() && isDigit(input.charAt(i + 1))) { i += 2; } else { i += 1; }
        return i;
    }

    /* ---- Character helpers ---- */
    private static boolean isDigit(char c)  { return c >= '0' && c <= '9'; }
    private static boolean isLetter(char c) { return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'); }

    /* ========================= Token ========================= */
    public static final class Token {
        public enum Type { DATE, ISSUE_KEYWORD, EQUALS, WORD, EOF }
        private final Type type;
        private final String term;

        public Token(Type type, String term) {
            this.type = type;
            this.term = term;
        }
        public Type getType() { return type; }
        public String getTerm() { return term; }
        @Override public String toString() { return type + "(" + term + ")"; }
    }
}