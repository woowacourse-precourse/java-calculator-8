package calculator.domain.validator;

import java.util.List;

public class InputValidator {
    private final List<Validator> validators;

    public InputValidator() {
        this.validators = List.of(
                new NegativeNumberValidator(),
                new RedefinedDelimiterValidator()

        );
    }

    public void validate(String input) {
        if (input == null || input.isEmpty()) {
            return;
        }
        for (Validator validator : validators) {
            validator.validate(input);
        }
    }
}
