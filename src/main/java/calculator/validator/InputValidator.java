package calculator.validator;

import calculator.exception.ErrorCode;

public class InputValidator {

    private static final String CUSTOM_DELIMITER_REGEX = "//\\D+\\\\n(\\d+\\D+)*\\d+";
    private static final String DEFAULT_DELIMITER_REGEX = "(\\d+\\D+)*\\d+";

    public static void validateInput(String input) {
        if(!(input.matches(CUSTOM_DELIMITER_REGEX) || input.matches(DEFAULT_DELIMITER_REGEX))) {
            throw new IllegalArgumentException(ErrorCode.INVALID_INPUT.getMessage());
        }
    }
}
