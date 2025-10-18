package calculator;

import java.util.regex.Pattern;

public class Calculator {

    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numberText = text;

        if (text.startsWith("//")) {
            int newLineIndex = text.indexOf("\n");
            String customDelimiter = text.substring(2, newLineIndex);
            numberText = text.substring(newLineIndex + 1);

            delimiter += "|" + Pattern.quote(customDelimiter);
        }

        String[] stringNumbers = numberText.split(delimiter);
        return sum(stringNumbers);
    }

    private int sum(String[] stringNumbers) {
        int total = 0;
        for (String s : stringNumbers) {
            total += Integer.parseInt(s);
        }
        return total;
    }
}
