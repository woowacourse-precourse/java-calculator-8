package calculator.parser;

import java.util.Arrays;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringSplitter {

    public static String[] split(String input, Set<String> delimiters) {
        if (input == null || input.isBlank()) {
            // 빈 문자열은 Calculator에서 0으로 처리
            return new String[0];
        }

        String delimiterRegex = buildDelimiterRegex(delimiters);
        String[] tokens = input.split(delimiterRegex, -1);
        validateTokens(tokens);
        return tokens;
    }

    private static String buildDelimiterRegex(Set<String> delimiters) {
        return delimiters.stream()
                .map(Pattern::quote) // 특수문자 안전하게 처리
                .collect(Collectors.joining("|"));
    }

    // 연속 구분자, 구분자로 끝나는 입력 방지
    private static void validateTokens(String[] tokens) {
        if (Arrays.stream(tokens).anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("잘못된 구분자 사용: 연속된 구분자 또는 구분자로 끝나는 입력은 허용되지 않습니다.");
        }
    }
}
