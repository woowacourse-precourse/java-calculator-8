package calculator.validator;

public class InputValidator {

    public static boolean isHaveCustomParser(String origin) {
        return origin.indexOf("//") == 0 && origin.indexOf("\\n") == 3;
    }

}
