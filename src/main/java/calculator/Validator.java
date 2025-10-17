package calculator;

public class Validator {
    private static final String BASIC_INPUT_PATTERN = "^[,:0-9]*$";

    private Validator() {
    }

    public static void validateCorrectInput(String input) {
        if (!input.matches(BASIC_INPUT_PATTERN)) {
            throw new IllegalArgumentException("올바르지 않은 형식 입력입니다.");
        }
    }
}
