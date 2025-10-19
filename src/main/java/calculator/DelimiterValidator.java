package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterValidator {

    public boolean checkBasicDelimiter(String text) {
        return text.matches("[\\d,:]+");
    }

    public DelimiterCheckResult checkCustomDelimiter(String text) {
        Matcher m = Pattern.compile("//(.)\n(.*)").matcher(text);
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
}
