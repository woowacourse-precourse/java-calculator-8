package calculator.validation;

import calculator.exception.ErrorMessage;

public final class NumberValidator {

    private NumberValidator() {}

    /**
     * // AND \n이 존재해야 함
     * 구분자는 비어있으면 안 됨
     * 구분자는 숫자로 시작 X(문자로 시작 + 숫자는 가능)
     * 구분자에 개행 문자를 포함할 수 없음
     */
    public static void validateCustomInput(String input) {
        int newlineIndex = input.indexOf('\n');

        // //과 커스텀 구분자 이후에 \n이 반드시 존재해야 함
        if (newlineIndex == -1) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        String customDelimiter = input.substring(2, newlineIndex);

        // 구분자가 빈 경우 금지
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        // 숫자 시작 금지
        if (Character.isDigit(customDelimiter.charAt(0))) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        // 개행문자 금지
        if (customDelimiter.contains("\n") || customDelimiter.contains("\r")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }
    }

    /**
     * 빈 값/공백만 있는 값 금지
     * 음수 금지
     * 문자 금지
     */
    public static void validateNumberToken(String num) {
        // 빈 값 및 공백 금지
        if (num == null || num.isEmpty() || num.contains("\n")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        // 음수 금지
        if (num.matches("-\\d+")) {
            throw new IllegalArgumentException(ErrorMessage.NEGATIVE_NOT_ALLOWED.errorMessage());
        }

        // 문자 금지
        if (!num.matches("\\d+")) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_FORMAT.errorMessage());
        }
    }
}
