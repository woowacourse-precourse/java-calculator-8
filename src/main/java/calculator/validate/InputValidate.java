package calculator.validate;

import calculator.constant.CalculatorConstants;
import calculator.model.parser.InputCustomParser;

public class InputValidate {
    public static boolean isDefaultForm(String input) {
        if (checkSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR)) {
            return true;
        }
        throw new IllegalArgumentException("입력 형식을 확인해주세요");
    }

    public static boolean isCustomForm(String input) {
        if (input.matches(CalculatorConstants.CUSTOM_DEFINE_REGEX)) {
            InputCustomParser inputCustomParse = new InputCustomParser(input);
            if (checkSeparator(inputCustomParse.getContent(), inputCustomParse.getCustomSeparator())) {
                return true;
            }
        }
        throw new IllegalArgumentException("커스텀 구분자 형식을 확인해 주세요.");
    }

    private static boolean checkSeparator(String input, String separator) {
        String regex = "^[" + separator + "0-9.]*$";
        return input.matches(regex);
    }
}