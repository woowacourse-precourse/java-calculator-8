package calculator;


/**
 * String for calculator input.
 */
public record InputString(String value) {
    static final int CUSTOM_TOKEN_LEN = 5;
    static final int CUSTOM_DELIMITER_INDEX = 2;

    /**
     * Creates an InputString. It does not allow null or empty strings.
     */
    public InputString {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or empty string");
        }
    }

    /**
     * Checks if that string has custom delimiter.
     */
    public boolean hasCustomDelimiter() {
        if (value.length() < CUSTOM_TOKEN_LEN) {
            return false; // it doesn't custom delimiter
        }

        // have to check -> is custom?
        return (value.charAt(0) == '/'
                && value.charAt(1) == '/'
                && value.charAt(3) == '\\'
                && value.charAt(4) == 'n');
    }

    /**
     * Extract calculating target from the userInput.
     */
    public String extractCalTarget() {
        if (hasCustomDelimiter()) {
            return value.substring(CUSTOM_TOKEN_LEN);
        }
        return value;
    }

    /**
     * Extract custom delimiter from the userInput.
     */
    public String extractDelimiter() {
        if (hasCustomDelimiter()) {
            return ",:" + value.charAt(CUSTOM_DELIMITER_INDEX);
        }
        return ",:";
    }
}
