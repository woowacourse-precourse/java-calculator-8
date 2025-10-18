package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static calculator.exception.CustomInputExceptionMessage.CUSTOM_SEPARATOR_DUPLICATE_DEFAULT;
import static calculator.exception.CustomInputExceptionMessage.CUSTOM_SEPARATOR_NOT_SINGLE_CHARACTER;

public class Separator {
    private static final String defaultSeparators = ",:";
    private String customSeparator = "";
    private static final String customSeparatorRegex = "//(.*?)(?=\\\\n)";
    private String inputValue = "";

    public Separator(String inputValue) {
        this.customSeparator = getCustomSeparator(inputValue);
        this.inputValue = inputValue;
    }

    public String getCustomSeparator(String inputValue) {
        Pattern pattern = Pattern.compile(customSeparatorRegex);
        Matcher matcher = pattern.matcher(inputValue);
        if (matcher.find()) {
            String separator = matcher.group(1);
            validateSingleCharacter(separator);
            validateNotDefaultSeparator(separator);
            return separator;
        }
        return "";
    }

    private static void validateSingleCharacter(String separator) {
        if (separator.length() > 1) {
            throw new IllegalArgumentException(CUSTOM_SEPARATOR_NOT_SINGLE_CHARACTER.getMessage());
        }
    }

    private static void validateNotDefaultSeparator(String separator) {
        if (defaultSeparators.contains(separator)) {
            throw new IllegalArgumentException(CUSTOM_SEPARATOR_DUPLICATE_DEFAULT.getMessage());
        }
    }

    public String[] split() {
        String splitRegex = getSplitRegex(customSeparator);
        if (customSeparator.isEmpty()) {
            return inputValue.split(splitRegex);
        } else {
            return inputValue.substring(5).split(splitRegex);
        }
    }

    private static String getSplitRegex(String customSeparator) {
        return "[" + defaultSeparators + customSeparator + "]";
    }
}
