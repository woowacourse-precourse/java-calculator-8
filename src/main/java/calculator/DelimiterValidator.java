package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterValidator {

    public boolean checkBasicDelimiter(String text) {
        return text.matches("[\\d,:]+");
    }

    public DelimiterCheckResult checkCustomDelimiter(String text) {
        Matcher m = Pattern.compile("//(.)\\\\n(.*)").matcher(text);
        if (!m.find()) {
            throw new IllegalArgumentException("Custom Delimiter Pattern not Match");
        }

        String customChar = m.group(1);
        String numbers = m.group(2);
        String delimiter = Pattern.quote(customChar);

        if (!numbers.matches("[" + Pattern.quote(customChar) + "\\d]+")) {
            throw new IllegalArgumentException("Use other Delimiter except Custom Delimiter");
        }

        return new DelimiterCheckResult(numbers, delimiter);
    }

    public static class DelimiterCheckResult {
        private final String text;
        private final String delimiter;

        public DelimiterCheckResult(String text, String delimiter) {
            this.text = text;
            this.delimiter = delimiter;
        }

        public String getText() {
            return text;
        }

        public String getDelimiter() {
            return delimiter;
        }
    }

    public void checkPositive(String text, String delimiter) {
        String[] tokens = text.split(delimiter);
        for (String token : tokens) {
            int num;
            try {
                num = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("NumberFormat error");
            }
            if (num <= 0) {
                throw new IllegalArgumentException("0 and negative number not permitted");
            }
        }
    }

    public DelimiterResult validate(String text) {
        String delimiter = ",|:";
        boolean custom = false;

        if (text.startsWith("//")) {
            DelimiterCheckResult customResult = checkCustomDelimiter(text);
            delimiter = customResult.getDelimiter();
            text = customResult.getText();
            custom = true;
        }

        if (!custom) {
            if (!checkBasicDelimiter(text)) {
                throw new IllegalArgumentException("Illegal input format");
            }
        }

        checkPositive(text, delimiter);

        return new DelimiterResult(text, delimiter, custom);
    }
}
