package calculator;

/**
 * String for delimiter.
 */
public record DelimiterString(String value) {
    /**
     * Creates an DelimiterString. It does not allow null or empty string.
     */
    public DelimiterString {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Delimiter cannot be null or empty string");
        }
    }
}
