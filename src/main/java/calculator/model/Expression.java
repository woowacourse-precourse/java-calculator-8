package calculator.model;

public record Expression(String header, String body) {

    public static final String CUSTOM_DELIMITER_PREFIX = "//";
    public static final String CUSTOM_DELIMITER_SUFFIX = "\n";

    public static Expression parse(final String inputValue) {
        validateEmptyInputValue(inputValue);
        return getExpression(inputValue);
    }

    private static Expression getExpression(final String inputValue) {
        if (inputValue.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            final int suffixIndexOf = inputValue.indexOf(CUSTOM_DELIMITER_SUFFIX);
            validateExistLastIndex(suffixIndexOf);
            return extractExpression(inputValue, suffixIndexOf);
        }
        return new Expression("", inputValue);
    }

    private static void validateEmptyInputValue(final String inputValue) {
        if (inputValue.isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력입니다. 빈문자열을 입력할 수 없습니다.");
        }
    }

    private static void validateExistLastIndex(final int suffixIndexOf) {
        if (suffixIndexOf < 0) {
            throw new IllegalArgumentException("잘못된 입력입니다. 커스텀 구분자를 등록하려면 \\n이 필요합니다.");
        }
    }

    private static Expression extractExpression(final String inputValue, int lastIndexOf) {
        return new Expression(inputValue.substring(2, lastIndexOf), inputValue.substring(lastIndexOf + 1));
    }
}
