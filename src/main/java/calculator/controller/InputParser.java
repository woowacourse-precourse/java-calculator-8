package calculator.controller;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("^//(.+)\\\\n(.+)$", Pattern.DOTALL);

    public ParsedInput parse(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

        if (matcher.matches()) {
            String customDelimiter = matcher.group(1);
            String expression = matcher.group(2);
            return new ParsedInput(expression, customDelimiter);
        }
        
        return new ParsedInput(input, null);
    }
}
