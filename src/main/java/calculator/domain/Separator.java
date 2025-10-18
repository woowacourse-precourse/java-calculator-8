package calculator.domain;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Separator {
    private static final String defaultSeparators = ",:";
    private String customSeparator = "";
    private static final String customSeparatorRegex = "//(.*?)(?=\\\\n)";

    public Separator(String inputValue) {
        this.customSeparator = getCustomSeparator(inputValue);
    }

    public String getCustomSeparator(String inputValue) {
        Pattern pattern = Pattern.compile(customSeparatorRegex);
        Matcher matcher = pattern.matcher(inputValue);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    public String[] split(String inputValue) {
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
