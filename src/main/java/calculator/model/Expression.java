package calculator.model;

public class Expression {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final int PREFIX_LENGTH = CUSTOM_DELIMITER_PREFIX.length();
    private static final int SUFFIX_LENGTH = CUSTOM_DELIMITER_SUFFIX.length();

    private final String customDelimiter;
    private final String numberExpression;

    private Expression(String customDelimiter, String numberExpression) {
        this.customDelimiter = customDelimiter;
        this.numberExpression = numberExpression;
    }

    public static Expression parse(final String inputValue) {
        validateNotEmpty(inputValue);

        if (hasCustomDelimiter(inputValue)) {
            return parseWithCustomDelimiter(inputValue);
        }

        return new Expression("", inputValue);
    }

    public String getCustomDelimiter() {
        return customDelimiter;
    }

    public String getNumberExpression() {
        return numberExpression;
    }


    private static void validateNotEmpty(final String inputValue) {
        if (inputValue == null || inputValue.isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력입니다. 빈문자열을 입력할 수 없습니다.");
        }
    }

    private static boolean hasCustomDelimiter(final String inputValue) {
        return inputValue.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private static Expression parseWithCustomDelimiter(final String inputValue) {
        final int suffixIndexOf = inputValue.indexOf(CUSTOM_DELIMITER_SUFFIX);
        validateExistLastIndex(suffixIndexOf);
        return extractExpression(inputValue, suffixIndexOf);
    }

    private static void validateExistLastIndex(final int suffixIndexOf) {
        if (suffixIndexOf == -1) {
            throw new IllegalArgumentException("잘못된 입력입니다. 커스텀 구분자를 등록하려면 \\n이 필요합니다.");
        }
    }

    private static Expression extractExpression(final String inputValue, int lastIndexOf) {
        String customDelimiter = inputValue.substring(PREFIX_LENGTH, lastIndexOf);
        String numberExpression = inputValue.substring(lastIndexOf + SUFFIX_LENGTH);
        return new Expression(customDelimiter, numberExpression);
    }
}
