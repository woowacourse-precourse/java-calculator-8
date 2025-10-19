package calculator.parsing;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RegexFactory {
    private static final String defaultRegex = ",|:";

    public static RegexRecord getDefaultRegex() {
        return new RegexRecord(defaultRegex);
    }

    public static RegexRecord getCustomRegex(String... delimiters) {
        String joined = Arrays.stream(delimiters)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
        return new RegexRecord(joined);
    }
}
