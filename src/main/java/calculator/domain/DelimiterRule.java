package calculator.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public final class DelimiterRule {

    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    private final List<String> delimiters;

    private DelimiterRule(List<String> delimiters) {
        this.delimiters = delimiters;
    }

    public static DelimiterRule defaults() {
        return new DelimiterRule(DEFAULT_DELIMITERS);
    }

    public static DelimiterRule withCustom(char customDelimiter) {
        List<String> allDelimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        allDelimiters.add(String.valueOf(customDelimiter));
        return new DelimiterRule(allDelimiters);
    }

    public String splitRegex() {
        return String.join("|", delimiters.stream()
            .map(Pattern::quote)
            .toList());
    }

    public List<String> delimiters() {
        return Collections.unmodifiableList(delimiters);
    }
}
