package calculator.validate;

import calculator.constant.CalculatorConstants;

public class InputValidate {
    public static boolean isDefaultForm(String input) {
        return checkSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR);
    }

    public static boolean isCustomForm(String input) {
        if (checkSeparator(input, CalculatorConstants.CUSTOM_SEPARATOR_REGEX)) {
            return true;
        }
        throw new IllegalArgumentException("구분자 정의가 잘못 되었습니다.");
    }

    public static boolean checkSeparator(String input, String separator) {
        String regex = "^[" + separator + "]*(?:[0-9]+(?:[" + separator + "]*[0-9]+)*)?[" + separator + "]*$";

        if (input.matches(regex)) {
            return true;
        }
        throw new IllegalArgumentException("구분자를 확인해 주세요");
    }
}
