package calculator.util;

import calculator.domain.Delimiter;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterExtractor {

    private static final String DEFAULT_DELIMITER = ",|:";
    private static final String REGEX = "\\[(.*?)]";

    private DelimiterExtractor() {
    }

    public static Delimiter extract(String expression) {
        if (!expression.startsWith("//")) {
            return Delimiter.from(DEFAULT_DELIMITER);
        }

        String header = getHeader(expression);
        List<String> delimiters = extractDelimiters(header);

        return Delimiter.from(String.join("|", delimiters));
    }

    private static String getHeader(String expression) {
        String normalized = expression.replace("\\n", "\n");
        String[] parts = normalized.split("\n", 2);
        return parts[0].substring(2);
    }

    private static List<String> extractDelimiters(String header) {
        List<String> delimiters = new ArrayList<>();
        Matcher matcher = Pattern.compile(REGEX).matcher(header);

        while (matcher.find()) {
            delimiters.add(Pattern.quote(matcher.group(1)));
        }

        if (delimiters.isEmpty()) {
            delimiters.add(Pattern.quote(header));
        }

        return delimiters;
    }

    public static String getOperandPart(String expression) {
        if (!expression.startsWith("//")) {
            return expression;
        }

        String normalized = expression.replace("\\n", "\n");
        String[] parts = normalized.split("\n", 2);

        if (parts.length < 2) {
            throw new IllegalArgumentException();
        }

        return parts[1];
    }
}
