package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Splitter {
    public static final String DELIMITER = ",|:";
    private static final Pattern CUSTOM_DELEMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");

    public String[] splitWithSeparator(String value) {
        Matcher matcher = CUSTOM_DELEMITER_PATTERN.matcher(value);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            return matcher.group(2).split(customDelimiter);
        }
        return value.split(DELIMITER);
    }
}
