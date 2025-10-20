package calculator;

public class Validator {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final String REGEX_SPECIAL_CHARS = ".+*?^$()[]{}|\\";

    public void validateNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력값이 null입니다.");
        }
    }

    public boolean isEmpty(String input) {
        return input.isEmpty();
    }

    public void validateCustomDelimiterFormat(String input) {
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return;
        }

        if (!input.contains(CUSTOM_DELIMITER_SUFFIX)) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
        }
    }

    public void validatePositive(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }

    public void validateDelimiterCharacter(String delimiter) {
        if (delimiter == null || delimiter.isEmpty()) {
            return;
        }

        for (char c : delimiter.toCharArray()) {
            if (REGEX_SPECIAL_CHARS.indexOf(c) != -1) {
                throw new IllegalArgumentException("정규식 특수문자는 구분자로 사용할 수 없습니다.");
            }
        }
    }
}