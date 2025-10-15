package calculator;

import java.util.List;
import java.util.stream.Stream;

public class StringSplitter {

    public List<String> split(
            final String text,
            final String delimiterRegex
    ) {
        return Stream.of(text.split(delimiterRegex)).toList();
    }

    public List<String> split(
            final String text,
            final List<String> delimiters
    ) {
        return split(text, toRegex(delimiters));
    }

    private String toRegex(final List<String> delimiters) {
        return String.join("|", delimiters);
    }
}
