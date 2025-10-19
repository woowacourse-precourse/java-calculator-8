package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

class Parser {
    private static final String DEFAULT_DELIMITERS = ",:";
    private static final String CUSTOM_PREFIX = "//";
    private static final char NEWLINE = '\n';
    private static final String DEFAULT_REGEX = "[" + DEFAULT_DELIMITERS + "]";

    List<String> parse(String input) {
        if (input == null) throw new IllegalArgumentException();

        if (input.startsWith(CUSTOM_PREFIX)) {
            int newlineIndex = input.indexOf(NEWLINE);
            if (newlineIndex == -1) throw new IllegalArgumentException();

            String delimiterPart = input.substring(CUSTOM_PREFIX.length(), newlineIndex);
            if (delimiterPart.length() != 1) throw new IllegalArgumentException();

            char custom = delimiterPart.charAt(0);
            if (Character.isISOControl(custom)) throw new IllegalArgumentException();

            // 커스텀 구분자 이후의 본문
            String body = input.substring(newlineIndex + 1);
            if (body.isEmpty()) throw new IllegalArgumentException();

            // 정규식: 기본(, :) + 커스텀 구분자
            String regex = "(?:" + DEFAULT_REGEX + "|" + Pattern.quote(String.valueOf(custom)) + ")";
            return Arrays.asList(body.split(regex, -1));
        }

        return Arrays.asList(input.split(DEFAULT_REGEX, -1));
    }
}