package calculator.domain.parser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    private static final String DEFAULT_DELIMITER_REGEX = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    public static Numbers parse(String txt) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(txt);

        if (matcher.find()) {
            // 커스텀 구분자 O
            String customDelimiter = Pattern.quote(matcher.group(1));
            String numToSplit = matcher.group(2);
            return new Numbers(numToSplit.split(customDelimiter));
        }

        // 커스텀 구분자 X
        return new Numbers(txt.split(DEFAULT_DELIMITER_REGEX));
    }
}