package calculator.validate;

import calculator.constant.CalculatorConstants;

public class InputValidate {
    public static boolean isDefaultForm(String input) {
        if (checkSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR)) {
            return true;
        };
        throw new IllegalArgumentException("입력형식을 확인해주세요");
    }

    public static boolean startCustomForm(String input) {
        if (input.matches(CalculatorConstants.CUSTOM_SEPARATOR_REGEX)) {
            return true;
        }
        throw new IllegalArgumentException("구분자 정의가 잘못 되었습니다.");
    }

    public static boolean checkSeparator(String input, String separator) {
        String regex = "^[" + separator + "0-9.]*$";

        return input.matches(regex);
    }
}
