package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    private static final Pattern CUSTOM_HEADER = Pattern.compile("^//(.)\\n(.*)$", Pattern.DOTALL);

    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String trimmed = input.trim();

        Matcher m = CUSTOM_HEADER.matcher(trimmed);
        String expression = trimmed;
        String splitRegex = "[,:]";

        if (m.matches()) {
            char custom = m.group(1).charAt(0);
            if (Character.isDigit(custom)) {
                throw new IllegalArgumentException("커스텀 구분자는 숫자일 수 없습니다.");
            }
            expression = m.group(2);

            splitRegex = "[,:" + Pattern.quote(String.valueOf(custom)) + "]";
        }

        String[] tokens = expression.split(splitRegex);
        int sum = 0;

        for (String t : tokens) {
            sum += Integer.parseInt(t.trim());
        }
        return sum;
    }
}

