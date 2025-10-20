package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    // Regex
    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    private static final int REGEX_GROUP_DELIMITER = 1;
    private static final int REGEX_GROUP_NUMBERS = 2;

    // Error Message
    private static final String ERROR_NOT_A_NUMBER = "[ERROR] 숫자 이외의 값이 포함되었습니다.";
    private static final String ERROR_NEGATIVE_NUMBER = "[ERROR] 음수는 입력할 수 없습니다.";

    /**
     * 계산기 메인 메서드
     * - 빈 문자열 또는 null 처리 후 하위 메서드에 위임
     */
    public int calculate(String input) {
        if (input == null || input.isEmpty()) { return 0; }

        String[] numbers = splitInput(input);
        return sum(numbers);
    }

    /**
     * 구분자(기본 또는 커스텀) 기준으로 분리
     */
    private String[] splitInput(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

        if (matcher.find()) {
            String customDelimiter = matcher.group(REGEX_GROUP_DELIMITER);
            String numbersString = matcher.group(REGEX_GROUP_NUMBERS);
            return numbersString.split(Pattern.quote(customDelimiter));
        }

        return input.split(DEFAULT_DELIMITER_REGEX);
    }

    /**
     * 숫자 배열의 합 계산 (Stream API 활용)
     */
    private int sum(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToInt(this::parseAndValidate) // 각 문자열을 파싱 및 검증
                .sum(); // 숫자 합
    }

    /**
     * 파싱과 유효성 검사
     */
    private int parseAndValidate(String numberStr) {
        int number = parseToInt(numberStr);
        validateIsNegative(number);
        return number;
    }

    /**
     * 문자열을 숫자로 변환 (빈 문자열, 숫자 아님 처리)
     */
    private int parseToInt(String numberStr) {
        try {
            if (numberStr.isEmpty()) throw new NumberFormatException();
            return Integer.parseInt(numberStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_A_NUMBER);
        }
    }

    /**
     * 음수 예외처리
     */
    private void validateIsNegative(int number) {
        if (number < 0) throw new IllegalArgumentException(ERROR_NEGATIVE_NUMBER);
    }
}