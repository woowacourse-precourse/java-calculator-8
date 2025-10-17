package calculator;

import java.util.regex.Pattern;

public class StringCalculator {

    private static final String DEFAULT_DELIMS = "[,:]";

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String numbers = input;
        String delimiterRegex = DEFAULT_DELIMS;

        // //<구분자>\n<숫자들>
        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            if (nl < 0) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
            }
            String custom = input.substring(2, nl);
            delimiterRegex = DEFAULT_DELIMS + "|" + Pattern.quote(custom);
            numbers = input.substring(nl + 1);
        }

        String[] tokens = numbers.split(delimiterRegex, -1);

        int sum = 0;
        for (String raw : tokens) {
            String s = raw.trim();
            if (s.isEmpty()) {
                throw new IllegalArgumentException("빈 토큰");
            }
            final int value;
            try {
                value = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아님: " + s);
            }
            if (value < 0) {
                throw new IllegalArgumentException("음수 허용 안됨: " + value);
            }
            sum += value;
        }
        return sum;
    }
}
