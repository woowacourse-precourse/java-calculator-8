package calculator;

public class Validator {
    private static final String BASIC_INPUT_PATTERN = "[,:\\d]*";
    private static final String NUMBER_FORMAT_PATTERN = "[1-9]\\d*";
    private static final char BASIC_INPUT_COMMA = ',';
    private static final char BASIC_INPUT_COLON = ':';

    private Validator() {
    }

    public static void validateNotBasicDelimiter(char customDelimiter) {
        if (isBasicDelimiter(customDelimiter)) {
            throw new IllegalArgumentException(ExceptionMessage.BASIC_DELIMITER_NOT_ALLOWED);
        }
    }

    public static void validateCorrectInput(String targetInput) {
        if (!targetInput.matches(BASIC_INPUT_PATTERN)) {
            throw new IllegalArgumentException(ExceptionMessage.INCORRECT_INPUT_FORMAT);
        }
    }

    public static void validateNumberFormat(String[] numbers) {
        for (String number : numbers) {
            if (!number.isEmpty() && !number.matches(NUMBER_FORMAT_PATTERN)) {
                throw new IllegalArgumentException(ExceptionMessage.INCORRECT_NUMBER_FORMAT);
            }
        }
    }

    private static boolean isBasicDelimiter(char customDelimiter) {
        return customDelimiter == BASIC_INPUT_COMMA || customDelimiter == BASIC_INPUT_COLON;
    }
}
