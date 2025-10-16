package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Delimiters {

    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");
    private final List<String> delimiters;

    private Delimiters(List<String> delimiters) {
        this.delimiters = new ArrayList<>(delimiters);
    }

    public static Delimiters from(Expression expression) {
        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        if (expression.hasCustomDelimiter()) {
            delimiters.add(expression.extractCustomDelimiter());
        }
        return new Delimiters(delimiters);
    }

    public String toRegex() {
        return delimiters.stream()
                .sorted((a, b) -> Integer.compare(b.length(), a.length()))
                .map(Pattern::quote)
                .collect(Collectors.joining("|", "(?:", ")+"));
    }

}
