package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberParser {
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.)\\\\n(.*)");
    private static final String DEFAULT_DELIMITERS = ",|:";

    public String[] parseNumbers(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (matcher.matches()) {
            String customDelimiter = Pattern.quote(matcher.group(1));
            String numbersPart = matcher.group(2);
            String finalDelimiters = DEFAULT_DELIMITERS + "|" + customDelimiter;
            return numbersPart.split(finalDelimiters);
        }

        return input.split(DEFAULT_DELIMITERS);
    }

}
