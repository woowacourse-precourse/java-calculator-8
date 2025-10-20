package calculator.utils;

import calculator.exception.CustomException;

public class InputValidator {

    private static final String VALIDATION_REGEX=  "^(//.+\\\\n[0-9,:;\\n]+|[0-9,:\\n]+)$";

    public void validateInput(String input) {
        if (input == null || input.isBlank() || !input.matches(VALIDATION_REGEX)) {
            throw new IllegalArgumentException(CustomException.INVALID_INPUT.getMessage());
        }
    }
}
