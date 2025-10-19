package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {
    private static final Pattern PATTERN = Pattern.compile("^(?://(.+)\\\\n)?(.*)$");

    public static Numbers parse(String text) {
        Matcher matcher = PATTERN.matcher(text);
        if (!matcher.matches()) {
            System.out.println("오류 발생");
        }

        String customDelimiter = matcher.group(1);
        String stringNumber = matcher.group(2);

        String delimiter = "[,:]";
        if (customDelimiter != null) {
            delimiter += "|" + Pattern.quote(customDelimiter);
        }

        return new Numbers(stringNumber.split(delimiter));
    }
}
