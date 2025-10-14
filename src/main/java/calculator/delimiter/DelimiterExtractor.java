package calculator.delimiter;

import java.util.Optional;

public class DelimiterExtractor {

    public Optional<Delimiter> extract(final String text) {
        if (!hasDelimiter(text)) {
            return Optional.empty();
        }
        final Delimiter delimiter = new Delimiter(text.substring(2, 3));

        return Optional.of(delimiter);
    }

    private boolean hasDelimiter(final String text) {
        return text.startsWith("//") && text.indexOf("\\n") == 3;
    }
}
