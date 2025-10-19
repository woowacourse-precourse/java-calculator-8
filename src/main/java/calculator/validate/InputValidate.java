package calculator.validate;

import calculator.constant.CalculatorConstants;
import calculator.model.parser.InputCustomParser;


public class InputValidate {
    public boolean isCorrectCustom(String input) {
        InputCustomParser parser = new InputCustomParser(input);
        String separator = parser.getCustomSeparator();
        String content = parser.getContent();

        return isCorrectSeparator(content, separator);
    }

    public boolean isDefaultForm(String input) {
        return isCorrectSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR);
    }

    public boolean isCustomForm(String input) {
        return input.matches(CalculatorConstants.CUSTOM_REGEX);
    }

    public boolean isCorrectSeparator(String input, String separator) {
        String regex = "^[" + separator + "0-9.]+$";
        return input.matches(regex);
    }
}