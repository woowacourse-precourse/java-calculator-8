package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class StringCalculator {

    private StringCalculator() { }

    public static int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        String s = input.trim();

        ParseSpec spec = parseSpec(s);   // 커스텀 구분자 헤더만 파싱
        if (spec.numbers.trim().isEmpty()) {
            return 0;
        }

        List<String> tokens = split(spec);  // 분리 및 trim

        // 다음 커밋에서 검증/합산 추가
        throw new UnsupportedOperationException("Validation/sum not implemented yet.");
    }

    // --- helper: header parsing ---
    private static ParseSpec parseSpec(String s) {
        if (!s.startsWith("//")) {
            return new ParseSpec(false, '\0', s);
        }
        int idx = s.indexOf('\n');
        if (idx < 0) {
            throw new IllegalArgumentException("custom delimiter format must contain newline");
        }
        String header = s.substring(2, idx);
        if (header.length() != 1) {
            throw new IllegalArgumentException("custom delimiter must be single character");
        }
        char d = header.charAt(0);
        String numbers = s.substring(idx + 1);
        return new ParseSpec(true, d, numbers);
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
