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
            return sum(stringNumbers);
        }

        if (text.contains(",") || text.contains(":")) {
            String[] stringNumbers = text.split("[,:]");
            return sum(stringNumbers);
        }

        return Integer.parseInt(text);
    }

    private int sum(String[] stringNumbers) {
        int total = 0;
        for (String s : stringNumbers) {
            total += Integer.parseInt(s);
        }
        return total;
    }
}
