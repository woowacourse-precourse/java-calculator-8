package calculator.validate;

import calculator.constant.RegexConstants;

public class InputValidate {
    public static boolean isUserDefineSeparate(String input) {
        return input.matches(RegexConstants.USER_SEPARATOR_REGEX);
    }

    public static boolean checkSeparator(String input, String separator) {
        String regex = "^[" + separator + "]*[0-9]+(?:[" + separator + "]*[0-9]+)*[" + separator + "]*$";

        if (input.matches(regex)) {
            return true;
        }
        throw new IllegalArgumentException();
    }
}
