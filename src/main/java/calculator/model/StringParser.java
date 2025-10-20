package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class StringParser {
    private static final String MSG_BAD_DELIMITER = "[형식오류] 잘못된 구분자 배치";
    private static final String MSG_NOT_NUMBER_PREFIX = "[형식오류] 숫자만 입력: '";
    private static final Pattern DEFAULT_DELIMITERS = Pattern.compile("[,:]");

    private record SplitPlan(Pattern delimiters, String body) {}

    public List<Integer> parse(String rawInput) {
        if (rawInput == null) return List.of();
        final String trimmed = rawInput.trim();
        if (trimmed.isEmpty()) return List.of();

        final SplitPlan plan = planFor(trimmed);
        final List<String> tokens = tokenize(plan.body, plan.delimiters);
        final List<Integer> numbers = new ArrayList<>(tokens.size());
        for (String token : tokens) {
            numbers.add(parseIntStrict(token));
        }
        return numbers;
    }

    private SplitPlan planFor(String trimmed) {
        if (trimmed.startsWith("//")) {
            final char delimiter = trimmed.charAt(2);
            final String body = trimmed.substring(4);
            final Pattern custom = Pattern.compile(Pattern.quote(String.valueOf(delimiter)));
            return new SplitPlan(custom, body);
        }
        return new SplitPlan(DEFAULT_DELIMITERS, trimmed);
    }

    private List<String> tokenize(String text, Pattern delimiters) {
        final String[] rawTokens = delimiters.split(text, -1);
        final List<String> tokens = new ArrayList<>(rawTokens.length);
        for (String token : rawTokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException(MSG_BAD_DELIMITER);
            }
            tokens.add(token);
        }
        return tokens;
    }

    private static int parseIntStrict(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(MSG_NOT_NUMBER_PREFIX + token + "'");
        }
    }
}