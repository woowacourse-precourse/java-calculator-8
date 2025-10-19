package calculator;

public class AdditionCalculator {

    private static final String USE_DEFAULT_SEPARATOR = "USE_DEFAULT_SEPARATOR";   // 기본 구분자를 사용함을 의미

    private static final String DEFAULT_SEPARATORS = ",:"; // [,:]로 split
    private static final String CUSTOM_SEPARATOR_PREFIX = "//";
    private static final String CUSTOM_SEPARATOR_SUFFIX = "\n";

    public static int calculate(String expression) {
        if (isEmpty(expression)) {
            return 0;
        }

        // 1. 구분자 찾기
        String separator = findSeparator(expression);

        // 2. 숫자 추출하기
        String numbers = getNumbers(expression, separator);

        // 3. 덧셈
        return sum(numbers, separator);

    }

    private static boolean isEmpty(String expression) {
        return expression == null || expression.isEmpty();
    }

    private static String findSeparator(String expression) {
        if (hasCustomSeparator(expression)) {
            return getCustomSeparator(expression);
        }
        return USE_DEFAULT_SEPARATOR;
    }

    private static boolean hasCustomSeparator(String expression) {
        // '//' 로 시작하는지 찾기
        if (!expression.startsWith(CUSTOM_SEPARATOR_PREFIX)) {
            return false;
        }

        // '//'로 시작하지만 '\n'로 끝나지않으면 유효하지 않음
        int suffixIndex = expression.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        if (suffixIndex == -1) {
            return false;
        }

        // '//' 와 '\n' 사이에 문자가 있어야 함
        String separator = expression.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);

        return !separator.isEmpty();
    }

    private static String getCustomSeparator(String expression) {
        int suffixIndex = expression.indexOf(CUSTOM_SEPARATOR_SUFFIX);

        if (suffixIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
        }

        String customSeparator = expression.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);

        if (customSeparator.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비었습니다.");
        }

        return customSeparator;
    }
}
