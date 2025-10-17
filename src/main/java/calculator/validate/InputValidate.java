package calculator.validate;

public class InputValidate {
    private static final String USER_SEPARATOR_REGEX = "^//n(^[^0-9.])\\n.*";

    public static boolean isUserDefineSeparate(String input) {
        if (input.matches(USER_SEPARATOR_REGEX)) {
            return true;
        }
        throw new IllegalArgumentException();
    }

    public static boolean checkSeparator(String input, String separator) {
        String regex = "^[" + separator + "]*[0-9]+(?:[" + separator + "]*[0-9]+)*[" + separator + "]*$";

        if (input.matches(regex)) {
            return true;
        }
        throw new IllegalArgumentException();
    }
}
