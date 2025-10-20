package calculator.domain.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Delimiter {

    COMMA(","),
    COLON(":");

    private final String content;

    Delimiter(String delimiter) {
        this.content = delimiter;
    }

    public static List<String> getAllDelimiters() {
        return Arrays.stream(values())
                .map(d->d.content)
                .collect(Collectors.toList());
    }
}
