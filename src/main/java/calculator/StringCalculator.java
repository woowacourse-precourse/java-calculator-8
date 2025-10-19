package calculator;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public final class StringCalculator {
    // Constants
    private static final Pattern CUSTOM_DELIMITER_HEADER = Pattern.compile("^//(.)\\\\n(.*)$");
    private static final String BASIC_DEFAULT = ",:";

    // Inner types
    private record DelimiterInfo(String delimiters, String body) { }

    // Public methods
    public static int sum(String str) {

        if (str.isEmpty()) return 0;
        if (str.trim().isEmpty()) throw new IllegalArgumentException();

        DelimiterInfo info = parseDelimiter(str);
        String[] tokens = tokenize(info);
        validateTokens(tokens);

        return calculateSum(tokens);
    }

    // Private methods
    private static DelimiterInfo parseDelimiter(String input) {

        // TODO 미구현
        return new DelimiterInfo(BASIC_DEFAULT, input);
    }

    private static String[] tokenize(DelimiterInfo info) {
        return info.body.split("[" + info.delimiters + "]");
    }

    private static void validateTokens(String[] tokens) {
        for (String t : tokens) {
            if (t.isEmpty())  throw new IllegalArgumentException();
            if (!t.matches("\\d+"))  throw new IllegalArgumentException();
        }
    }

    private static int calculateSum(String[] tokens) {
        int sum = 0;
        for (String t : tokens) {
            sum += Integer.parseInt(t);
        }
        return sum;
    }

    // Private constructor
    private StringCalculator() {}
}
