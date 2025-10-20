package calculator.util;

import calculator.domain.Delimiter;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterExtractor {

    private static final String DEFAULT = ",|:";

    private DelimiterExtractor() {
    }

    public static String extract(String expression) {
        if (expression.startsWith("//")) {
            String normalized = expression.replace("\\n", "\n");
            String[] parts = normalized.split("\n", 2);

            if (parts.length < 2) {
                throw new IllegalArgumentException();
            }

            String header = parts[0].substring(2);

            List<String> delimiters = new ArrayList<>();
            Matcher matcher = Pattern.compile("\\[(.*?)]").matcher(header);

            while (matcher.find()) {
                delimiters.add(Pattern.quote(Delimiter.from(matcher.group(1)).delimiter()));
            }

            if (delimiters.isEmpty()) {
                delimiters.add(Pattern.quote(Delimiter.from(header).delimiter()));
            }

            return String.join("|", delimiters);
        }

        return DEFAULT;
    }

    public static String getOperandPart(String expression) {
        if (expression.startsWith("//")) {
            String normalized = expression.replace("\\n", "\n");
            String[] parts = normalized.split("\n", 2);

            if (parts.length < 2) {
                throw new IllegalArgumentException();
            }

            return parts[1];
        }
        return expression;
    }
}
