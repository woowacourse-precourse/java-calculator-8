package calculator.input;

import static calculator.constant.ErrorMessage.DELIMITER_NOT_FOUND;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.*)\\\\n(.*)$");

    private InputParser() {}

    public static String extractDelimiter(String input) {
        Matcher matcher = CUSTOM_PATTERN.matcher(input);

        if (!matcher.matches()) {
            return "";
        }

        String delimiter = matcher.group(1);
        if (delimiter.isEmpty()){
            throw new IllegalArgumentException(DELIMITER_NOT_FOUND);
        }
        return delimiter;
    }

    public static String extractBody(String input) {
        Matcher matcher = CUSTOM_PATTERN.matcher(input);

        if (!matcher.matches()){
            return input;
        }

        return matcher.group(2);
    }
}
