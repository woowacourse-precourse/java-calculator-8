package calculator;

import java.util.regex.Pattern;

final class StringCalculator {
    private StringCalculator() {}

    static int add(String input) {
        if (input == null || input.isEmpty()) return 0;

        String[] tokens;
        if (input.startsWith("//")) {
            int nlReal = input.indexOf('\n', 2);
            int nlLit  = input.indexOf("\\n", 2);

            int splitPos;
            int markerLen;
            if (nlReal >= 0 && (nlLit < 0 || nlReal < nlLit)) {
                splitPos = nlReal;
                markerLen = 1;
            } else if (nlLit >= 0) {
                splitPos = nlLit;
                markerLen = 2;
            } else {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
            }

            String delimiter = input.substring(2, splitPos);
            if (delimiter.length() != 1) {
                throw new IllegalArgumentException("구분자는 한 글자만 허용");
            }

            String body = input.substring(splitPos + markerLen);
            tokens = body.split(Pattern.quote(delimiter), -1);
        } else {
            tokens = input.split("[,:]", -1);
        }

        int sum = 0;
        for (String raw : tokens) {
            if (!raw.equals(raw.strip())) throw new IllegalArgumentException("공백 금지");
            if (raw.isEmpty()) throw new IllegalArgumentException("빈 토큰");
            if (!raw.chars().allMatch(Character::isDigit)) throw new IllegalArgumentException("숫자만");

            int n = Integer.parseInt(raw);
            if (n <= 0) throw new IllegalArgumentException("양수만");

            sum += n;
        }
        return sum;
    }
}
