package calculator;

import java.util.regex.Pattern;

public class Calculator {

    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        if (text.startsWith("//")) {
            int newLineIndex = text.indexOf("\n");
            String customDelimiter = text.substring(2, newLineIndex);
            String numbers = text.substring(newLineIndex + 1);
            String[] stringNumbers = numbers.split(Pattern.quote(customDelimiter));
            int sum = 0;

            for (String s : stringNumbers) {
                sum += Integer.parseInt(s);
            }

            return sum;
        }

        if (text.contains(",") || text.contains(":")) {
            String[] stringNumbers = text.split("[,:]");
            int sum = 0;

            for (String s : stringNumbers) {
                sum += Integer.parseInt(s);
            }

            return sum;
        }

        return Integer.parseInt(text);
    }
}
