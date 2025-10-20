package calculator;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Delimiter {

    private static final String DEFAULT1 = ",";
    private static final String DEFAULT2 = ":";
    private static final int CUSTOM_DELIMITER_INDEX = 2;

    private final String[] delimiter;

    public Delimiter() {
        this.delimiter = new String[]{DEFAULT1, DEFAULT2};
    }

    public Delimiter(String delimiter) {
        validate(delimiter);
        this.delimiter = new String[]{DEFAULT1, DEFAULT2, delimiter};
    }

    public String getCustomDelimiter() {
        return this.delimiter[CUSTOM_DELIMITER_INDEX];
    }

    public String getDelimiterRegex() {
        return Arrays.stream(delimiter)
                .map(Pattern::quote)
                .collect(Collectors.joining("|", "(", ")"));
    }

    private void validate(String delimiter) {
        if (delimiter.length() != 1) {
            throw new IllegalArgumentException();
        }

        if (delimiter.matches("[\\da-zA-Z가-힣]")) {
            throw new IllegalArgumentException();
        }
    }
}
