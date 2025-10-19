package calculator.domain;

import static calculator.domain.Constants.*;

public class Validator {
    private Validator() {}

    private static void validateTokens(String[] tokens) {
        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException("잘못된 구분자 위치입니다.");
            }

            try {
                int number = Integer.parseInt(token);
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자 이외의 값이 포함되어 있습니다: " + token);
            }
        }
    }

    public static void validate(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 null입니다.");
        }

        if (input.isEmpty()) {
            return;
        }

        if(input.startsWith(CUSTOM_DELIMITER_PREFIX)){
            int suffixIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
            if (suffixIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            int prefixLength = CUSTOM_DELIMITER_PREFIX.length();
            int suffixLength = CUSTOM_DELIMITER_SUFFIX.length();

            String numbers = input.substring(suffixIndex + suffixLength);
            String customDelimiter = input.substring(prefixLength, suffixIndex);
            String safeDelimiter = StringUtils.escapeRegex(customDelimiter);

            validateTokens(numbers.split(safeDelimiter, -1));
            return;
        }

        validateTokens(input.split(DEFAULT_DELIMITER, -1));
    }
}