package calculator;

import java.util.regex.Pattern;

class StringCalculator {

    private static final Pattern DIGITS = Pattern.compile("^[0-9]+$");
    private static final Pattern DEFAULT_DELIMS = Pattern.compile("[,:]");

    private StringCalculator() { }

    public static int add(String rawInput) {
        if (rawInput == null) return 0;

        String input = normalize(rawInput);
        if (input.isBlank()) return 0;

        Parsed parsed = parse(input);
        String[] tokens = split(parsed);

        long sum = 0;
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty() || !DIGITS.matcher(t).matches()) {
                throw new IllegalArgumentException("숫자 형식 아님");
            }

            int v = Integer.parseInt(t);
            if (v <= 0) { // 스펙: 양수만 허용
                throw new IllegalArgumentException("양수만 허용");
            }
            sum += v;
            if (sum > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("합계 초과");
            }
        }
        return (int) sum;
    }

    private static String normalize(String s) {
        s = s.trim();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
            s = s.substring(1, s.length() - 1);
        }
        // 리터럴 \n 을 실제 개행으로 통일
        s = s.replace("\\n", "\n");
        return s;
    }

    private static Parsed parse(String input) {
        if (!input.startsWith("//")) {
            return new Parsed(null, input, false);
        }

        int nl = input.indexOf('\n');
        if (nl < 0) {
            throw new IllegalArgumentException("커스텀 구분자 포맷 오류");
        }

        String delimiter = input.substring(2, nl);
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자");
        }

        String body = input.substring(nl + 1);
        return new Parsed(delimiter, body, true);
    }

    private static String[] split(Parsed p) {
        if (p.hasCustom) {
            String quoted = Pattern.quote(p.custom);
            return p.body.split(quoted, -1); // -1: 빈 토큰도 잡아서 검증
        }
        return DEFAULT_DELIMS.split(p.body, -1);
    }

    // Java 21 레코드: 간결 + 불변
    private record Parsed(String custom, String body, boolean hasCustom) { }
}
