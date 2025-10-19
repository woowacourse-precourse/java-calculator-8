package calculator;

public class InputFormatValidator {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public static String validate(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException("공백만 존재합니다.");
        }

        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return validateCustomFormat(input);
        }
        return "";
    }

    private static String validateCustomFormat(String input) {
        if (!input.contains(CUSTOM_DELIMITER_SUFFIX)) {
            throw new IllegalArgumentException("\\n이 존재하지 않습니다.");
        }

        int suffixIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (suffixIndex != 3) {
            throw new IllegalArgumentException("//와 \\n 사이에 단일 문자의 구분자가 있어야 합니다.");
        }

        return input.substring(CUSTOM_DELIMITER_PREFIX.length(), suffixIndex);
    }
}
