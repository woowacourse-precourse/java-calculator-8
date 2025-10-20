package calculator.validate;

import calculator.constant.CalculatorConstants;
import calculator.error.ErrorType;
import calculator.model.parser.InputParser;
import java.util.regex.Pattern;


public class InputValidate {
    public boolean isDefaultForm(String input) {
        if (!matchesSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR)) {
            throw new IllegalArgumentException(ErrorType.INPUT_DEFAULT_ERROR.getMessage());
        }
        return true;
    }

    public boolean isCustomForm(String input) {
        if (input.matches(CalculatorConstants.CUSTOM_REGEX)) {
            if (!isCorrectCustom(input)) {
                throw new IllegalArgumentException(ErrorType.INPUT_CUSTOM_ERROR.getMessage());
            }
        }
        return true;
    }

    private boolean isCorrectCustom(String input) {
        InputParser parser = new InputParser.Builder().from(input).build();
        String separator = parser.getSeparator();
        String content = parser.getContent();

        return matchesSeparator(content, separator);
    }

    private boolean matchesSeparator(String input, String separator) {
        String regex = "^[" + Pattern.quote(separator) + "0-9.]+$";
        return input.matches(regex);
    }
}