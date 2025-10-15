package calculator.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Splitter {
    private static final String DELIMITER = ",|:";
    private static final Pattern CUSTOM_DELEMITER_PATTERN = Pattern.compile("//(.)\\\\n(.*)");
    private static final int CUSTOM_DELIMITER_GROUP_INDEX = 1;
    private static final int SPLIT_GROUP_INDEX = 2;

    public static String[] splitWithDelimiter(String value) {
        Matcher matcher = CUSTOM_DELEMITER_PATTERN.matcher(value);
        if (matcher.find()) {
            String customDelimiter = matcher.group(CUSTOM_DELIMITER_GROUP_INDEX);
            return matcher.group(SPLIT_GROUP_INDEX).split(customDelimiter);
        }
        return value.split(DELIMITER);
    }
}
