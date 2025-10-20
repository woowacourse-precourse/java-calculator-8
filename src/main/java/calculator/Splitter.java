package calculator;

import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Splitter {
    private static final Splitter INSTANCE = new Splitter();

    public String[] split(String text, Set<Character> separators) {
        String separatorRegex = getSeparatorRegex(separators);
        return text.split(separatorRegex);
    }

    private String getSeparatorRegex(Set<Character> separators) {
        return separators.stream()
                .map(String::valueOf)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }

    public static Splitter getInstance() {
        return INSTANCE;
    }

    private Splitter() {

    }
}

