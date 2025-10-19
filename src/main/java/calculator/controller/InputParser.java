package calculator.controller;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_REGEX = "^//(.+)\\\\n(.+)$";
    private static final int DELIMITER_GROUP_INDEX = 1;
    private static final int EXPRESSION_GROUP_INDEX = 2;
    
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile(CUSTOM_DELIMITER_REGEX, Pattern.DOTALL);

    public ParsedInput parse(String input) {
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
            String customDelimiter = matcher.group(DELIMITER_GROUP_INDEX);
            String expression = matcher.group(EXPRESSION_GROUP_INDEX);
            return new ParsedInput(expression, customDelimiter);
        }

        return new ParsedInput(input, null);
    }
}
