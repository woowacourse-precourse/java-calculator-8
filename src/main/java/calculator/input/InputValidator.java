package calculator.input;

import calculator.constant.ErrorMessage;

public class InputValidator {

    private InputValidator() {}

    public static void validateNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ErrorMessage.NULL_INPUT);
        }
    }
}
