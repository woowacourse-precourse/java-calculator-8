package calculator.util;

import java.util.Arrays;
import java.util.List;

public final class Splitter {
    private Splitter() {
    }

    public static List<String> split(final String inputValue, final String delimiters) {
        return Arrays.stream(inputValue.split(delimiters))
                .filter(s -> !s.isEmpty())
                .map(String::trim)
                .toList();
    }
}