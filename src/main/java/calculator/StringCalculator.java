package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class StringCalculator {

    private StringCalculator() { }

    public static int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0; // 공백만 입력 포함
        }
        String s = input.trim();

        ParseSpec spec = parseSpec(s);   // 커스텀 구분자 헤더 파싱
        validateCustomDelimiter(spec);   // 커스텀 구분자 유효성 검사

        if (spec.numbers.trim().isEmpty()) {
            return 0;
        }

        List<String> tokens = split(spec);  // 토큰 분리 및 trim
        validateTokens(tokens);             // 토큰 유효성 검사

        return sum(tokens);                 // 합산
    }

    // --- helper: header parsing ---
    private static ParseSpec parseSpec(String s) {
        if (!s.startsWith("//")) {
            return new ParseSpec(false, '\0', s);
        }

        // 실제 개행 '\n' 또는 리터럴 "\\n" 모두 허용
        int idx = s.indexOf('\n');
        int sepLen = 1; // 구분 문자열 길이
        if (idx < 0) {
            idx = s.indexOf("\\n");
            sepLen = 2;
        }
        if (idx < 0) {
            throw new IllegalArgumentException("custom delimiter format must contain newline");
        }

        String header = s.substring(2, idx);
        if (header.length() != 1) {
            throw new IllegalArgumentException("custom delimiter must be single character");
        }
        char d = header.charAt(0);
        String numbers = s.substring(idx + sepLen);
        return new ParseSpec(true, d, numbers);
    }

    // --- helper: custom delimiter validation ---
    private static void validateCustomDelimiter(ParseSpec spec) {
        if (!spec.hasCustom) {
            return;
        }
        char d = spec.delimiter;
        if (Character.isDigit(d) || Character.isWhitespace(d) || d == '\n' || d == '\r') {
            throw new IllegalArgumentException("invalid custom delimiter");
        }
    }

    // --- helper: splitting ---
    private static List<String> split(ParseSpec spec) {
        String s = spec.numbers;
        List<String> out = new ArrayList<>();
        if (spec.hasCustom) {
            String regex = Pattern.quote(String.valueOf(spec.delimiter));
            for (String t : s.split(regex, -1)) {
                out.add(t.trim());
            }
        } else {
            for (String t : s.split("[,:]", -1)) {
                out.add(t.trim());
            }
        }
        return out;
    }

    // --- helper: token validation ---
    private static void validateTokens(List<String> tokens) {
        for (String t : tokens) {
            if (t.isEmpty()) {
                throw new IllegalArgumentException("empty token");
            }
            // 정수만 허용(부호/소수점/문자 불가)
            if (!t.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("non-integer: " + t);
            }
            int v;
            try {
                v = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("invalid integer: " + t);
            }
            if (v <= 0) {
                throw new IllegalArgumentException("only positive integers (>0) allowed: " + t);
            }
        }
    }

    // --- helper: summation ---
    private static int sum(List<String> tokens) {
        int acc = 0;
        for (String t : tokens) {
            acc += Integer.parseInt(t);
        }
        return acc;
    }

    // --- data holder ---
    private static final class ParseSpec {
        final boolean hasCustom;
        final char delimiter;
        final String numbers;

        ParseSpec(boolean hasCustom, char delimiter, String numbers) {
            this.hasCustom = hasCustom;
            this.delimiter = delimiter;
            this.numbers = numbers;
        }
    }
}
