package calculator;

import java.util.regex.Pattern;

public class StringCalculator {


    static int add(String input) {
        if (input == null || input.isEmpty()) return 0;

        if (input.startsWith("//")) {
            int nl = input.indexOf('\n', 2);
            String delimiter = input.substring(2, nl);
            String body = input.substring(nl + 1);

            String[] tokens = body.split(Pattern.quote(delimiter));
            int sum = 0;
            for (String t : tokens) {
                sum += Integer.parseInt(t); // 유효성 검증은 다음 단위
            }
            return sum;
        }

        // 기본 구분자(, :)
        String[] tokens = input.split("[,:]");
        int sum = 0;
        for (String t : tokens) {
            sum += Integer.parseInt(t);
        }
        return sum;
    }
}


