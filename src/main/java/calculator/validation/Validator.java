package calculator.validation;

public class Validator {

    public static boolean isNullOrBlank(String input) {
        return input == null || input.isBlank();
    }

}
