package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

final class Delimiter {
    private static final String HEADER_PREFIX = "//";
    private static final char NEWLINE = '\n';
    private static final String DEFAULT_REGEX = ",|:"; // 기본 구분자

    private final String regex;     // split에 사용할 정규식
    private final boolean hasHeader;

    private Delimiter(String regex, boolean hasHeader) {
        this.regex = regex;
        this.hasHeader = hasHeader;
    }

    static Delimiter from(String input) {
        if (input.startsWith(HEADER_PREFIX)) {
            int idx = input.indexOf(NEWLINE);
            if (idx < 0) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
            String header = input.substring(HEADER_PREFIX.length(), idx);
            if (header.length() != 1) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
            String custom = Pattern.quote(header); // 특수문자도 안전하게
            return new Delimiter(custom + "|" + DEFAULT_REGEX, true);
        }
        return new Delimiter(DEFAULT_REGEX, false);
    }

    String stripHeader(String input) {
        if (!hasHeader) return input;
        int idx = input.indexOf(NEWLINE);
        return input.substring(idx + 1);
    }

    List<String> split(String numbers) {
        // -1: 연속 구분자 등 빈 토큰 유지 -> 검증에서 잡기
        String[] raw = numbers.split(this.regex, -1);
        List<String> tokens = new ArrayList<>(raw.length);
        for (String s : raw) tokens.add(s.trim()); // 토큰 trim
        return tokens;
    }
}
