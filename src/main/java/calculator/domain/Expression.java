package calculator.domain;

public record Expression(
        String value
) {

    public Expression {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException();
        }

        if (!value.equals(value.trim())) {
            throw new IllegalArgumentException();
        }
    }

    public static Expression from(String value) {
        return new Expression(value);
    }
}
