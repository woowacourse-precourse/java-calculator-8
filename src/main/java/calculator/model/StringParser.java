package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class StringParser {
    private static final String MSG_BAD_DELIMITER = "[형식오류] 잘못된 구분자 배치";
    private static final String MSG_NOT_NUMBER_PREFIX = "[형식오류] 숫자만 입력: '";
    private static final Pattern DEFAULT_DELIMITERS = Pattern.compile("[,:]");

    public List<Integer> parse(String rawInput) {
        if (rawInput == null) return List.of();
        final String trimmed = rawInput.trim();
        if (trimmed.isEmpty()) return List.of();

        if (trimmed.startsWith("//")) {
            final char delimiter = trimmed.charAt(2);
            final String body = trimmed.substring(4);
            final Pattern custom = Pattern.compile(Pattern.quote(String.valueOf(delimiter)));
            return parseByPattern(body, custom);
        }

        return parseByPattern(trimmed, DEFAULT_DELIMITERS);
    }

    private List<Integer> parseByPattern(String text, Pattern delimiters) {
        final String[] tokens = delimiters.split(text, -1);
        final List<Integer> numbers = new ArrayList<>(tokens.length);

        for (String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException(MSG_BAD_DELIMITER);
            }
            numbers.add(parseIntStrict(token));
        }
        return numbers;
    }

    private static int parseIntStrict(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(MSG_NOT_NUMBER_PREFIX + token + "'");
        }
    }
}