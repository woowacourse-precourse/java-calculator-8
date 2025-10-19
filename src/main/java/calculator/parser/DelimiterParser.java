package calculator.parser;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterParser {

    private static final Set<String> DEFAULT_DELIMITERS = new LinkedHashSet<>();
    static {
        DEFAULT_DELIMITERS.add(",");
        DEFAULT_DELIMITERS.add(":");
    }
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.+)\\\\n(.*)");

    public static Set<String> extractDelimiters(String input) {
        if (input == null || input.isBlank()) {
            return DEFAULT_DELIMITERS;
        }

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);

            Set<String> allDelimiters = new LinkedHashSet<>(DEFAULT_DELIMITERS);
            allDelimiters.add(customDelimiter);
            return allDelimiters;
        }

        if (input.startsWith("//")) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다. (예: //;\\n1;2;3)");
        }

        return DEFAULT_DELIMITERS;
    }

    public static String removeDelimiterSection(String input) {
        if (input == null || input.isBlank()) return "";

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            return matcher.group(2);
        }
        return input;
    }
}
