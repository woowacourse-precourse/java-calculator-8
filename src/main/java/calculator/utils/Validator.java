package calculator.utils;

import calculator.parser.ParserConstants;

public class Validator {

    private static final int MIN_CUSTOM_FORMAT_LENGTH = 3;
    private static final String COMMA = ",";
    private static final String COLON = ":";
    private static final String DOT = ".";

    private static final String ERROR_INVALID_CUSTOM_FORMAT = "잘못된 커스텀 구분자 형식입니다.";
    private static final String ERROR_INVALID_BASE_FORMAT = "잘못된 기본 구분자 형식입니다.";
    private static final String ERROR_EMPTY_TOKEN = "잘못된 구분자 형식입니다.";
    private static final String ERROR_DECIMAL_NOT_ALLOWED = "소수는 허용되지 않습니다.";
    private static final String ERROR_NOT_A_NUMBER = "숫자가 아닌 값이 포함되어 있습니다.";
    private static final String ERROR_NEGATIVE_NOT_ALLOWED = "음수는 허용되지 않습니다.";

    private Validator() {}

    public static void validateInput(String input) {
        if (input.startsWith(ParserConstants.CUSTOM_PREFIX)) {
            validateCustomFormat(input);
        } else {
            validateBaseFormat(input);
        }
    }

    private static void validateCustomFormat(String input) {
        int end = input.indexOf(ParserConstants.CUSTOM_DELIMITER);
        if (end < MIN_CUSTOM_FORMAT_LENGTH) {
            throw new IllegalArgumentException(ERROR_INVALID_CUSTOM_FORMAT);
        }
    }

    private static void validateBaseFormat(String input) {
        if (input.isEmpty()) return;

        if (!input.contains(COMMA) && !input.contains(COLON)) {
            throw new IllegalArgumentException(ERROR_INVALID_BASE_FORMAT);
        }
    }

    public static void validateToken(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException(ERROR_EMPTY_TOKEN);
        }

        if (token.contains(DOT)) {
            throw new IllegalArgumentException(ERROR_DECIMAL_NOT_ALLOWED);
        }

        long number = parseNumber(token);

        if (number < 0) {
            throw new IllegalArgumentException(ERROR_NEGATIVE_NOT_ALLOWED);
        }
    }

    private static long parseNumber(String token) {
        try {
            return Long.parseLong(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_NOT_A_NUMBER);
        }
    }
}