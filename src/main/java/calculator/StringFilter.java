package calculator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringFilter {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    public String[] split(String text) {
        if (text == null || text.isEmpty()) {
            return new String[0]; // 빈 배열 반환
        }

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (matcher.find()) {

            String customDelimiter = matcher.group(1);
            String numberString = matcher.group(2);

            return numberString.split(Pattern.quote(customDelimiter));

        } else {

            return text.split("[,:]");
        }
    }
}