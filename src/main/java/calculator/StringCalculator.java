package calculator;

import java.util.Arrays;
import java.util.Objects;

public final class StringCalculator {
    private static final String DEFAULT_DELIMITERS_REGEX = ",|:";
    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_END_MARK = "\\n"; // 리터럴 '\', 'n'

    private StringCalculator() {}

    public static int add(String rawInput) {
        if (rawInput == null || rawInput.isBlank()) {
            return 0;
        }
        String input = rawInput.trim();

        ParseResult parsed = parse(input);
        enforceNoMixingWhenCustom(parsed);

        String[] tokens = splitKeepingEmpty(parsed);
        return sumValidated(tokens);
    }

    private static ParseResult parse(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return new ParseResult(DEFAULT_DELIMITERS_REGEX, input, false);
        }

        int end = input.indexOf(CUSTOM_END_MARK, CUSTOM_PREFIX.length());
        if (end == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. 예) //;\\n1;2;3");
        }

        String delimiter = input.substring(CUSTOM_PREFIX.length(), end);
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 단일 문자만 허용됩니다.");
        }

        String numbers = input.substring(end + CUSTOM_END_MARK.length());
        String customRegex = java.util.regex.Pattern.quote(delimiter);
        return new ParseResult(customRegex, numbers, true);
    }

    private static void enforceNoMixingWhenCustom(ParseResult parsed) {
        if (!parsed.isCustom) {
            return;
        }
        if (parsed.numbers.contains(",") || parsed.numbers.contains(":")) {
            throw new IllegalArgumentException("커스텀 구분자 사용 시 기본 구분자 혼용은 불가합니다.");
        }
    }

    private static String[] splitKeepingEmpty(ParseResult parsed) {
        return parsed.numbers.split(parsed.delimitersRegex, -1);
    }

    private static int sumValidated(String[] tokens) {
        return Arrays.stream(tokens)
                .map(StringCalculator::toPositiveInt)
                .reduce(0, Integer::sum);
    }

    private static int toPositiveInt(String token) {
        String t = token.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
        }
        if (!t.matches("\\d+")) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + t);
        }
        int n = Integer.parseInt(t);
        if (n <= 0) {
            throw new IllegalArgumentException("양수만 허용됩니다: " + t);
        }
        return n;
    }

    private record ParseResult(String delimitersRegex, String numbers, boolean isCustom) {
        private ParseResult {
            Objects.requireNonNull(delimitersRegex);
            Objects.requireNonNull(numbers);
        }
    }
}
