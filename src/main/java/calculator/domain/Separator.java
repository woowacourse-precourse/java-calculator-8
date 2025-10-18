package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static calculator.exception.CustomInputExceptionMessage.CUSTOM_DELIMITER_DUPLICATE_DEFAULT;
import static calculator.exception.CustomInputExceptionMessage.CUSTOM_DELIMITER_NOT_SINGLE_CHARACTER;

public class Separator {
    private static final String defaultDelimiters = ",:";
    private String customDelimiter = "";
    private static final String customDelimiterRegex = "//(.*?)(?=\\\\n)";
    private String inputValue = "";

    public Separator(String inputValue) {
        this.customDelimiter = getCustomDelimiter(inputValue);
        this.inputValue = inputValue;
    }

    public String getCustomDelimiter(String inputValue) {
        Pattern pattern = Pattern.compile(customDelimiterRegex);
        Matcher matcher = pattern.matcher(inputValue);
        if (matcher.find()) {
            String delimiter = matcher.group(1);
            validateSingleCharacter(delimiter);
            validateNotDefaultDelimiters(delimiter);
            return delimiter;
        }
        return "";
    }

    private static void validateSingleCharacter(String delimiter) {
        if (delimiter.length() > 1) {
            throw new IllegalArgumentException(CUSTOM_DELIMITER_NOT_SINGLE_CHARACTER.getMessage());
        }
    }

    private static void validateNotDefaultDelimiters(String delimiter) {
        if (defaultDelimiters.contains(delimiter)) {
            throw new IllegalArgumentException(CUSTOM_DELIMITER_DUPLICATE_DEFAULT.getMessage());
        }
    }

    public String[] split() {
        String splitRegex = getSplitRegex(customDelimiter);
        if (customDelimiter.isEmpty()) {
            return inputValue.split(splitRegex);
        } else {
            return inputValue.substring(5).split(splitRegex);
        }
    }

    private static String getSplitRegex(String customDelimiter) {
        return "[" + defaultDelimiters + customDelimiter + "]";
    }
}
