package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParser {
    private static final Pattern PATTERN = Pattern.compile("^(?://(.+)\\\\n)?(.*)$");

    public static Numbers parse(String text) {
        Matcher matcher = PATTERN.matcher(text);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("커스텀 구분자 구문이 잘못되었습니다. 올바른 구문은 \"//(커스텀 구분자)\\\\n\"입니다.");
        }

        String customDelimiter = matcher.group(1);
        String stringNumber = matcher.group(2);

        String delimiter = "[,:]";
        if (customDelimiter != null) {
            delimiter += "|" + Pattern.quote(customDelimiter);
        }

        validate(stringNumber, delimiter);
        return new Numbers(stringNumber.split(delimiter));
    }

    private static void validate(String stringNumber, String delimiter) {
        String validateString = stringNumber.replaceAll(delimiter, "")
                .replaceAll("[0-9]", "");

        if (!validateString.isEmpty()) {
            throw new IllegalArgumentException("잘못된 구분자가 입력되었습니다.");
        }
    }
}
