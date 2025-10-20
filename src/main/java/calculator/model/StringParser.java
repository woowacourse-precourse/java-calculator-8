package calculator.model;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final Pattern CUSTOM_DELIMITER_PATTERN =
            Pattern.compile("^//(.*)\\\\n(.*)$");

    public String[] parse(String input){
        if(isCustomDelimiter(input)){
            return splitByCustomDelimiter(input);
        }
        return splitByDefaultDelimiter(input);
    }

    private String[] splitByDefaultDelimiter(String input) {
        return input.split(DEFAULT_DELIMITER);
    }

    private boolean isCustomDelimiter(String input) {
        return input.startsWith(CUSTOM_DELIMITER_PREFIX);
    }

    private String[] splitByCustomDelimiter(String input) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
        }
        String customDelimiter = matcher.group(1);
        String numbers = matcher.group(2);

        String combinedDelimiterPattern = DEFAULT_DELIMITER + "|" + Pattern.quote(customDelimiter);

        return numbers.split(combinedDelimiterPattern);
    }
}