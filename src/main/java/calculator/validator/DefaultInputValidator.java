package calculator.validator;

import calculator.error.ErrorMessages;

import java.util.regex.Pattern;

public class DefaultInputValidator implements InputValidator {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//.+\\\\n.*$");

    @Override
    public void validate(String input) {
        if (input == null) throw new IllegalArgumentException(ErrorMessages.INPUT_NULL);
        if (input.isBlank()) return;

        if (input.startsWith("//") && !CUSTOM_HEADER.matcher(input).matches()) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_CUSTOM_DELIMITER);
        }
    }
}