package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringAddCalculator {
    private static final String DEFAULT_DELIMS = "[,:]";
    private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$"); // //;\n1;2;3

    private StringAddCalculator() {}

    public static int add(String input) {
        if (input == null || input.isBlank()) return 0;

        input = input.replace("\\n", "\n");

        String[] tokens = tokenize(input);
        validate(tokens);

        long sum = 0;
        for (String t : tokens) {
            int n = Integer.parseInt(t);
            sum += n;
            if (sum > Integer.MAX_VALUE) throw new IllegalArgumentException("[ERROR] int overflow");
        }
        return (int) sum;
    }

    private static String[] tokenize(String input) {
        Matcher m = CUSTOM.matcher(input);
        if (m.matches()) {
            String delim = Pattern.quote(m.group(1)); // 1글자 커스텀 구분자
            String body = m.group(2);
            if (body.isEmpty()) throw new IllegalArgumentException("[ERROR] 잘못된 입력 형식");
            return body.split(delim);
        }
        return input.split(DEFAULT_DELIMS);
    }

    private static void validate(String[] tokens) {
        for (String s : tokens) {
            if (s == null || s.isBlank()) throw new IllegalArgumentException("[ERROR] 빈 토큰");
            if (!s.matches("\\d+")) throw new IllegalArgumentException("[ERROR] 숫자만 허용");
            int n = Integer.parseInt(s);
            if (n <= 0) throw new IllegalArgumentException("[ERROR] 0/음수 불가");
        }
    }
}
