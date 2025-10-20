package calculator.model;

import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Delimiters {
    private static final String DEFAULT_DELIMITER_COMMA = ",";
    private static final String DEFAULT_DELIMITER_COLON = ":";
    private static final Set<String> DEFAULT_DELIMITER = Set.of(DEFAULT_DELIMITER_COMMA, DEFAULT_DELIMITER_COLON);

    private final Set<String> allDelimiters;

    private Delimiters(final String customizeDelimiters) {
        validateCustomDelimiter(customizeDelimiters);
        this.allDelimiters = createPatten(customizeDelimiters);
    }

    public static Delimiters from(final String customizeDelimiters) {
        return new Delimiters(customizeDelimiters);
    }

    public String getPattern() {
        return allDelimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }

    private void validateCustomDelimiter(String customizeDelimiters) {
        if (DEFAULT_DELIMITER.stream().anyMatch(customizeDelimiters::contains)) {
            throw new IllegalArgumentException("커스텀 구분자는 기본 구분자를 포함할 수 없습니다");
        }
    }

    private Set<String> createPatten(final String customizeDelimiters) {
        if (customizeDelimiters.isEmpty()) {
            return DEFAULT_DELIMITER;
        }
        return Stream.concat(DEFAULT_DELIMITER.stream(), Stream.of(customizeDelimiters))
                .collect(Collectors.toUnmodifiableSet());
    }
}
