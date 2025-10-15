package calculator.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterParser {

    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    public ParseResult parse(String input) {
        String delimiter = DEFAULT_DELIMITER;
        String numberString = input;

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.find()) {
            delimiter = Pattern.quote(matcher.group(1));
            numberString = matcher.group(2);
        }

        return new ParseResult(delimiter, numberString);
    }

    public record ParseResult(String delimiter, String numberString) {
    }
}
