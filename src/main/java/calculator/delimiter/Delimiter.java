package calculator.delimiter;

public record Delimiter(
        String value
) {

    public Delimiter {
        if (value == null || value.isEmpty() || isNumber(value)) {
            throw new IllegalArgumentException("구분자는 숫자가 될 수 없으며, 빈 값일 수 없습니다.");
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
