package calculator;

import java.util.ArrayList;
import java.util.List;

public class StringParser {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SEPARATOR = "\\n";
    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");

    public int[] extractNumbers(String input) {
        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        String processedInput = parseCustomDelimiter(input, delimiters);

        String regex = buildDelimiterRegex(delimiters);
        String[] numberStrings = processedInput.split(regex);

        return parseAndValidateNumbers(numberStrings);
    }

    private String parseCustomDelimiter(String input, List<String> delimiters) {
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return input;
        }

        int separatorIndex = input.indexOf(CUSTOM_DELIMITER_SEPARATOR);
        if (separatorIndex == -1) {
            return input;
        }

        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), separatorIndex);
        delimiters.add(customDelimiter);
        return input.substring(separatorIndex + CUSTOM_DELIMITER_SEPARATOR.length());
    }

    private String buildDelimiterRegex(List<String> delimiters) {
        StringBuilder regex = new StringBuilder("[");
        for (String delimiter : delimiters) {
            regex.append(delimiter);
        }
        regex.append("]");
        return regex.toString();
    }

    private int[] parseAndValidateNumbers(String[] numberStrings) {
        int[] result = new int[numberStrings.length];
        for (int i = 0; i < numberStrings.length; i++) {
            int number = Integer.parseInt(numberStrings[i]);
            if (number < 0) {
                throw new IllegalArgumentException();
            }
            result[i] = number;
        }
        return result;
    }
}
