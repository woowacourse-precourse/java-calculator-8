package calculator.util;

import calculator.domain.CustomDelimiter;
import calculator.domain.DefaultDelimiter;
import calculator.domain.Delimiter;
import calculator.domain.Numbers;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterNumbersParser {

    private static final String CUSTOM_DELIMITER = "customDelimiter";
    private static final String NUMBERS = "numbers";
    private static final String CUSTOM_DELIMITER_REGEX = "^//(?<" + CUSTOM_DELIMITER + ">.+)\\n(?<" + NUMBERS + ">.+)";

    public static Delimiter parseDelimiter(String input) {
        Pattern pattern = Pattern.compile(CUSTOM_DELIMITER_REGEX);
        Matcher matcher = pattern.matcher(input);
        if (matcher.matches()) {
            return new CustomDelimiter(matcher.group(CUSTOM_DELIMITER));
        }
        return new DefaultDelimiter();
    }

    public static Numbers parseNumbers(String input) {
        Pattern pattern = Pattern.compile(CUSTOM_DELIMITER_REGEX);
        Matcher matcher = pattern.matcher(input);
        if (matcher.matches()) {
            String numbers = matcher.group(NUMBERS);
            return new Numbers(numbers);
        }
        return new Numbers(input);
    }
}
