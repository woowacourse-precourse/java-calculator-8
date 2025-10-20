package calculator.service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Add {
    private static final Pattern DEFAULT = Pattern.compile("[,:]");
    public int add(String input) {
        if (input == null) {
            return 0;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return 0;
        }
        Parsed parsed = parseDelimiter(s);
        List<String> tokens = split(parsed.body,parsed.pattern);
        List<Integer> nums = toIntegers(tokens);

        return sum(nums); //
    }
    private List<String> split(String body, Pattern p) {
        if (body.isEmpty()) {
            return List.of();
        }
        String[] parts = p.split(body, -1);
        return Arrays.asList(parts);
    }
    // 상수 변환
    private List<Integer> toIntegers(List<String> tokens) {
        return tokens.stream()
            .map(this::isEmpty)
            .map(this::isNumber)
            .map(Integer::parseInt)
            .map(this::isNegative)
            .toList();
    }
    private int sum(List<Integer> nums) {
        int result = 0;
        for (int n : nums) {
            result += n;
        }
        return result;
    }

    private Parsed parseDelimiter(String s) {
        if (!s.startsWith("//")) {
            return new Parsed(s, DEFAULT);
        }
        int nl = s.indexOf('\n');
        if (nl >= 0) {
            String header = s.substring(2, nl);
            char d = isVaildDelimeter(header);
            Pattern p = Pattern.compile(Pattern.quote(header));
            String body = s.substring(nl + 1);
            return new Parsed(body, p);
        }
        int end = s.indexOf("\\n");
        if (end >= 0) {
            String header = s.substring(2, end);
            char d = isVaildDelimeter(header);
            Pattern p = Pattern.compile(Pattern.quote(header));
            String body = s.substring(end + 2);
            return new Parsed(body, p);
        }
        throw new IllegalArgumentException("커스텀 구분자 형식 오류");
    }

    private static final class Parsed {
        final String body;
        final Pattern pattern;
        Parsed(String body, Pattern pattern) {
            this.body = body;
            this.pattern = pattern;
        }
    }

    private char isVaildDelimeter(String header) {
        if (header == null || header.length() != 1) {
            throw new IllegalArgumentException("구분자는 한 글자여야 합니다.");
        }
        char d = header.charAt(0);
        if (Character.isDigit(d)) {
            throw new IllegalArgumentException("구분자는 숫자일 수 없습니다.");
        }
        if (Character.isWhitespace(d)) {
            throw new IllegalArgumentException("구분자는 공백일 수 없습니다.");
        }
        if (d == '-') {
            throw new IllegalArgumentException("구분자는 '-'일 수 없습니다.");
        }
        return d;
    }
    private String isEmpty(String token) {
        if (token == null) {
            throw new IllegalArgumentException("빈 토큰입니다.");
        }
        String t = token.trim();
        if (!t.isEmpty()) {
            return t;
        }
        throw new IllegalArgumentException("빈 토큰입니다.");
    }
    private String isNumber(String token) {
        for (int i = 0; i < token.length(); i++) {
            char ch = token.charAt(i);
            if (ch < '0' || ch > '9') {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되었습니다: " + token);
            }
        }
        return token;
    }
    private int isNegative(int n) {
        if (n >= 0) {
            return n;
        }
        throw new IllegalArgumentException("음수는 허용되지 않습니다: " + n);
    }
}


