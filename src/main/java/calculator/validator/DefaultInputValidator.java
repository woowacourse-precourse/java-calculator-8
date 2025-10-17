package calculator.validator;

import calculator.error.ErrorMessages;

import java.util.regex.Pattern;

public class DefaultInputValidator implements InputValidator {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//.+\\\\n.*$");
    private static final Pattern VALID_DEFAULT_INPUT = Pattern.compile("^[0-9,:]*$");

    @Override
    public void validate(String input) {
        if (input == null) throw new IllegalArgumentException(ErrorMessages.INPUT_NULL);
        if (input.isBlank()) return;

        if (input.startsWith("//")) {
            if (!CUSTOM_HEADER.matcher(input).matches()) {
                throw new IllegalArgumentException(ErrorMessages.INVALID_CUSTOM_DELIMITER);
            }
            return;
        }

        if (!VALID_DEFAULT_INPUT.matcher(input).matches()) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_SEPARATOR_FORMAT);
        }
    }
}