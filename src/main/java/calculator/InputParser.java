package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    private static final Pattern CUSTOM_PATTERN = Pattern.compile("//(.)\\\\n(.*)");   // 커스텀 구분자
    private static final String DEFAULT_DELIMITERS = ",|:";

    public static String[] split(String text) {
        Matcher m = CUSTOM_PATTERN.matcher(text);

        if (m.find()) {
            String customDelimiter = m.group(1);
            String content = m.group(2);

            return content.split(Pattern.quote(customDelimiter));
        }

        return text.split(DEFAULT_DELIMITERS);
    }
}
