package calculator;

import java.util.regex.Pattern;

public class Validator {
    private static final String BASIC_INPUT_PATTERN = "[,:\\d]*";
    private static final String NUMBER_FORMAT_PATTERN = "[1-9]\\d*";
    private static final int CUSTOM_DELIMITER_INSERT_INDEX = 3;

    private Validator() {
    }

    public static void validateNotBasicDelimiter(char customDelimiter) {
        if (customDelimiter == (',') || customDelimiter == (':')) {
            throw new IllegalArgumentException("기본 구분자는 커스텀 구분자로 사용할 수 없습니다.");
        }
    }

    public static void validateCorrectInput(String targetInput) {
        if (!targetInput.matches(BASIC_INPUT_PATTERN)) {
            throw new IllegalArgumentException("올바르지 않은 형식 입력입니다.");
        }
    }

    public static void validateCorrectInput(String targetInput, String customDelimiter) {
        String temp = buildCustomInputPattern(customDelimiter);
        if (!targetInput.matches(Pattern.quote(temp))) {
            throw new IllegalArgumentException("올바르지 않은 형식 입력입니다.");
        }
    }

    public static void validateNumberFormat(String[] numbers) {
        for (String number : numbers) {
            if (!number.isEmpty() && !number.matches(NUMBER_FORMAT_PATTERN)) {
                throw new IllegalArgumentException("0 또는 선행 0이 포함된 숫자는 사용할 수 없습니다.");
            }
        }
    }

    private static String buildCustomInputPattern(String customDelimiter) {
        StringBuilder customInputPattern = new StringBuilder(BASIC_INPUT_PATTERN);
        customInputPattern.insert(CUSTOM_DELIMITER_INSERT_INDEX, customDelimiter);
        return customInputPattern.toString();
    }
}
