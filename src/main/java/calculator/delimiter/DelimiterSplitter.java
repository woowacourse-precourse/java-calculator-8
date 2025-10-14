package calculator.delimiter;

import calculator.StringSplitter;
import java.util.List;

public final class DelimiterSplitter {

    private final StringSplitter stringSplitter;

    public DelimiterSplitter(final StringSplitter stringSplitter) {
        this.stringSplitter = stringSplitter;
    }

    public List<String> split(
            final String text,
            final Delimiters delimiters
    ) {
        final List<String> rawDelimiters = delimiters.getDelimiters()
                .stream()
                .map(Delimiter::value)
                .toList();

        return stringSplitter.split(text, rawDelimiters);
    }
}
