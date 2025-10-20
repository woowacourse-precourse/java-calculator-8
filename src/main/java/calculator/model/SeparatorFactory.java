package calculator.model;

import static calculator.exception.ErrorMessages.INVALID_CUSTOM_DELIMITER_FORMAT;

import java.util.List;

/**
 * 구분자(Separator)를 생성하는 클래스
 */
public class SeparatorFactory {
    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    public static Separator createSeparator(String input) {
        if (input == null || input.isEmpty()) {
            return new Separator(DEFAULT_DELIMITERS, false);
        }

        if (input.startsWith("//")) {
            String[] parts = input.split("\n", 2);
            // \n 기준으로 문자열을 최대 2조각으로 나눈다. ex. "//;\n1;2;3" -> ["//;", "1;2;3"]
            if (parts.length < 2) { // \n이 없거나, 잘못된 형식일 경우(커스텀 구분자가 올바르게 설정 X)
                throw new IllegalArgumentException(INVALID_CUSTOM_DELIMITER_FORMAT);
            }
            String rawDelimiter = parts[0].substring(2); // "//;" -> ";"
            Separator separator = new Separator(List.of(rawDelimiter), true);
            return separator;
        }

        return new Separator(DEFAULT_DELIMITERS, false);
    }
}
