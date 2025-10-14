package calculator.delimiter;

public record Delimiter(
        String value
) {

    public Delimiter {
        if (value == null || value.isEmpty() || isNumber(value)) {
            throw new IllegalArgumentException();
        }
    }

    private boolean isNumber(final String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (final NumberFormatException e) {
            return false;
        }
    }
}
