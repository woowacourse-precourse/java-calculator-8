package calculator.validator;

public class InputValidator {

    public static boolean isHaveCustomParser(String origin) {
        if (origin.indexOf("//") == 0 && origin.indexOf("\\n") != 3) {
            throw new IllegalArgumentException("커스텀 구분자가 입력되어야 합니다.");
        }
        return origin.indexOf("//") == 0 && origin.indexOf("\\n") == 3;
    }

}
