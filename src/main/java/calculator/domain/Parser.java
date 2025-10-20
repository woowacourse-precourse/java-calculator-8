package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {

    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\n(.*)");

    private final String input;

    public Parser(String input) {
        this.input = input;
    }

    public String[] parse() {
        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.matches()) {
            String customDelimiter = Pattern.quote(matcher.group(1));
            String numbers = matcher.group(2);
            return numbers.split(customDelimiter);
        }
        return input.split(DEFAULT_DELIMITERS);
    }
}
