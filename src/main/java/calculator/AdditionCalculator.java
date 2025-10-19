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
}
