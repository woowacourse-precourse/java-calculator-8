package calculator.processor;

import java.util.regex.Pattern;

public class DelimiterProcessor {

    private static final Pattern BASIC_DELIM_PATTERN = Pattern.compile("[,:]");

    public String[] basicDelimiterProcess(String input) {
        return BASIC_DELIM_PATTERN.split(input);
    }

    public String[] customDelimiterProcess(String input) {
        int customDelimiterEndIndex = input.indexOf('\n');

        return numbersSplit(input, customDelimiterEndIndex);
    }

    private String[] numbersSplit(String input, int customDelimiterEndIndex) {
        String customDelimiter = input.substring(2, customDelimiterEndIndex);
        String numbersRaw = input.substring(customDelimiterEndIndex + 1);

        return numbersRaw.split(Pattern.quote(customDelimiter));
    }
}