package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class StringParser {
    private static final Pattern DEFAULT_DELIMITERS = Pattern.compile("[,:]");
    private static final Pattern HDR = Pattern.compile("^//(.)\n(.*)$", Pattern.DOTALL);

    private static final String MSG_BAD_DELIMITER = "[형식오류] 잘못된 구분자 배치";
    private static final String MSG_NOT_NUMBER_PREFIX = "[형식오류] 숫자만 입력: '";
    private static final String MSG_CUSTOM_FORMAT = "[형식오류] 커스텀 구분자 형식: //<d>\\n";

    private record SplitPlan(Pattern delimiters, String body) { }

    public List<Integer> parse(String rawInput) {
        if (rawInput == null) return List.of();
        final String trimmed = rawInput.trim();
        if (trimmed.isEmpty()) return List.of();

        final SplitPlan plan = planFor(trimmed);
        if (plan.body.isEmpty()) return List.of();

        final List<String> tokens = tokenize(plan.body, plan.delimiters);
        final List<Integer> numbers = new ArrayList<>(tokens.size());
        for (String token : tokens) {
            numbers.add(parseIntStrict(token));
        }
        return numbers;
    }

    private SplitPlan planFor(String s) {
        var m = HDR.matcher(s);
        if (m.matches()) {
            final String delimiterChar = m.group(1);
            final String body = m.group(2);
            final Pattern custom = Pattern.compile(Pattern.quote(delimiterChar));
            return new SplitPlan(custom, body);
        }

        if (s.startsWith("//")) {
            throw new IllegalArgumentException(MSG_CUSTOM_FORMAT);
        }

        return new SplitPlan(DEFAULT_DELIMITERS, s);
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