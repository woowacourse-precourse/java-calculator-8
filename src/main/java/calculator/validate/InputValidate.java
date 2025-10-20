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
        final String NUMBER = "-?\\d+(\\.\\d+)?";
        String sep = "[" + Pattern.quote(separator) + "]";

        // 구분자에 '.' 포함되면 불허
        if (separator.contains(".")) {
            return false;
        }

        String numberOnly = "^" + NUMBER + "$"; // 숫자만
        String separatorOnly = "^" + sep + "+$"; // 구분자만
        // 숫자/구분자 혼합 (시작·끝 구분자, 연속 구분자 허용)
        String mixed = "^(" + sep + "*(" + NUMBER + "(" + sep + "+" + NUMBER + ")*)?" + sep + "*)$";

        return input.matches(numberOnly) || input.matches(separatorOnly) || input.matches(mixed);
    }
}
