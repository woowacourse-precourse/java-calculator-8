package calculator.domain;

public record Delimiter(
        String delimiter
) {

    public Delimiter {
        validate(delimiter);
    }

    private void validate(String delimiter) {
        if (delimiter == null || delimiter.isEmpty()) {
            throw new IllegalArgumentException();
        }
    }

    public static Delimiter from(String delimiterStr) {
        return new Delimiter(delimiterStr);
    }

    public String pattern() {
        return delimiter;
    }
}
