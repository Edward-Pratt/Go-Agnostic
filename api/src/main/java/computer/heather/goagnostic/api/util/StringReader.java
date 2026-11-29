package computer.heather.goagnostic.api.util;


/*
Mostly the same as Brigadier's equivalent.
Allows for parsing commands nicely on pre-brigadier minecraft versions.
 */

/**
 * A cursor-based string reader used by Go!Agnostic's legacy command parser. Can also be used for custom parsing.
 */
public class StringReader {

    private static final char SYNTAX_ESCAPE = '\\';
    private static final char DOUBLE_QUOTE = '"';
    private static final char SINGLE_QUOTE = '\'';

    private final String string;
    private int cursor;

    /**
     * Copy a reader, including its current cursor position.
     * @param other the reader to copy.
     */
    public StringReader(final StringReader other) {
        this.string = other.string;
        this.cursor = other.cursor;
    }

    /**
     * Create a reader positioned at the start of the input.
     * @param string the string to read.
     */
    public StringReader(String string) {
        this.string = string;
    }

    /**
     * @return the complete input string.
     */
    public String getString() {
        return string;
    }

    /**
     * Set the cursor without bounds checking.
     * @param cursor the new character offset, from zero to the total length inclusive.
     */
    public void setCursor(int cursor) {
        this.cursor = cursor;
    }

    /**
     * @return the number of characters remaining.
     */
    public int getRemainingLength() {
        return string.length() - cursor;
    }
    
    /**
     * @return the total length of the input.
     */
    public int getTotalLength() {
        return string.length();
    }
    
    
    /**
     * @return the remaining input without advancing the cursor.
     */
    public String getRemaining() {
        return string.substring(cursor);
    }

    /**
     * @param length the number of characters to check for.
     * @return whether at least that many characters remain.
     */
    public boolean canRead(final int length) {
        return cursor + length <= string.length();
    }

    /**
     * @return whether another character can be read.
     */
    public boolean canRead() {
        return canRead(1);
    }
    
    /**
     * @return the next character without advancing the cursor.
     * @throws IndexOutOfBoundsException if there is no next character.
     */
    public char peek() {
        return string.charAt(cursor);
    }

    /**
     * @param offset the offset from the current cursor.
     * @return the character at that offset without advancing the cursor.
     * @throws IndexOutOfBoundsException if the resulting position is outside the input.
     */
    public char peek(int offset) {
        return string.charAt(cursor + offset);
    }

    /**
     * Read a character and advance the cursor.
     * @return the character read.
     * @throws IndexOutOfBoundsException if there is no next character.
     */
    public char read() {
        return string.charAt(cursor++);
    }

    /**
     * Advance the cursor by one character without bounds checking.
     */
    public void skip() {
        cursor++;
    }

    /**
     * Read all remaining input and advance to the end.
     * @return the remaining input.
     */
    public String readAll() {
        String ret = getRemaining();
        setCursor(getTotalLength());
        return ret;
    }

    /**
     * @param c the character to check.
     * @return whether the character is a single or double quote.
     */
    public static boolean isQuote(char c) {
        return c == DOUBLE_QUOTE || c == SINGLE_QUOTE;
    }
    
    /**
     * @param c the character to check.
     * @return whether the character is a digit, minus sign or decimal point. This doesn't validate a complete number.
     */
    public static boolean isAllowedNumber(final char c) {
        return c >= '0' && c <= '9' || c == '.' || c == '-';
    }

    /**
     * Advance past consecutive whitespace characters.
     */
    public void skipWhitespace() {
        while (canRead() && Character.isWhitespace(peek())) {
            read();
        }
    }



    //Lots of helper methods below


    
    /**
     * Read a quoted or unquoted string. Doesn't skip leading whitespace.
     * @return the string read, or an empty string if no input remains.
     * @throws ParseException For when a quoted string is malformed.
     */
    public String readString() throws ParseException {
        if (!canRead()) {
            return "";
        }
        final char next = peek();
        if (isQuote(next)) {
            skip();
            return readStringUntil(next);
        }
        return readUnquotedString();
    }

    /**
     * Read until the given terminator, consuming it. A backslash can escape the terminator or another backslash.
     * @param terminator the character marking the end of the string.
     * @return the string read, with escapes resolved.
     * @throws ParseException For when the terminator is missing or an invalid escape is encountered.
     */
    public String readStringUntil(char terminator) throws ParseException {
        final StringBuilder result = new StringBuilder();
        boolean escaped = false;
        while (canRead()) {
            final char c = read();
            if (escaped) {
                if (c == terminator || c == SYNTAX_ESCAPE) {
                    result.append(c);
                    escaped = false;
                } else {
                    setCursor(cursor - 1);
                    throw new ParseException("Invalid escape was used when parsing string!", String.valueOf(c), result.toString());
                }
            } else if (c == SYNTAX_ESCAPE) {
                escaped = true;
            } else if (c == terminator) {
                return result.toString();
            } else {
                result.append(c);
            }
        }
        throw new ParseException("Expected end of quote but couldn't find it!", result.toString());
    }

    /**
     * Read until whitespace or the end of the input, leaving whitespace unread.
     * @return the string read.
     */
    public String readUnquotedString() {
        final int start = cursor;
        while (canRead() && !Character.isWhitespace(peek())) {
            skip();
        }
        return string.substring(start, cursor);
    }



    /**
     * Read a string and interpret it as true or false (case-sensitive).
     * @return the parsed boolean.
     * @throws ParseException For when a boolean cannot be parsed.
     */
    public boolean readBoolean() throws ParseException {
        final int start = cursor;
        final String value = readString();
        if (value.isEmpty()) {
            throw new ParseException("Error parsing boolean: ", "Provided value was empty");
        }

        if (value.equals("true")) {
            return true;
        } else if (value.equals("false")) {
            return false;
        } else {
            cursor = start;
            throw new ParseException("Error parsing boolean: ", "Provided value is not true or false", value);
        }
    }
    

    /**
     * Read a signed 32-bit integer. Doesn't skip leading whitespace.
     * @return the parsed integer.
     * @throws ParseException For when the input is not a valid integer.
     */
    public int readInt() throws ParseException {
        final int start = cursor;
        while (canRead() && isAllowedNumber(peek())) {
            skip();
        }
        final String number = string.substring(start, cursor);
        if (number.isEmpty()) {
            throw new ParseException("Expected integer was empty!", string.substring(start));
        }
        try {
            return Integer.parseInt(number);
        } catch (final NumberFormatException ex) {
            cursor = start;
            throw new ParseException("Provided number was not a valid integer!", number);
        }
    }



    //Exceptions
    /**
     * For when input cannot be parsed as expected.
     */
    public static class ParseException extends Exception {

		/**
		 * @param strings the parts of the error message, joined with newlines.
		 */
		public ParseException(String... strings) {
            super(String.join("\n", strings));
		}

    }



}
