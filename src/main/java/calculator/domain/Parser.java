package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {

    private static final String DEFAULT_DELIMITERS = ",|:";

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.)\\\\n(.*)$");

    public String[] parse(String input) {

        if (input == null || input.isEmpty()) {
            return new String[0];
        }

        String delimiterRegex = DEFAULT_DELIMITERS;
        String numbersPart = input;

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            numbersPart = matcher.group(2);
            delimiterRegex = Pattern.quote(customDelimiter);
        }

        return numbersPart.split(delimiterRegex);
    }
}