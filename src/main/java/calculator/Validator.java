package calculator;

public class Validator {
    private static final String BASIC_INPUT_PATTERN = "[,:\\d]*";
    private static final String NUMBER_FORMAT_PATTERN = "[1-9]\\d*";

    private Validator() {
    }

    public static void validateCorrectInput(String input) {
        if (!input.matches(BASIC_INPUT_PATTERN)) {
            throw new IllegalArgumentException("올바르지 않은 형식 입력입니다.");
        }
    }

    public static void validateNumberFormat(String[] numbers) {
        for (String number : numbers) {
            if (!number.isEmpty() && !number.matches(NUMBER_FORMAT_PATTERN)) {
                throw new IllegalArgumentException("0 또는 선행 0이 포함된 숫자는 사용할 수 없습니다.");
            }
        }
    }
}
