package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import static calculator.constants.Delimiter.*;

public class InputParser {

    public List<Integer> parse(String input) {
        return input.startsWith(CUSTOM_SEPARATOR_PREFIX) ? parseCustom(input) : parseDefault(input);
    }

    private List<Integer> parseCustom(String input) {
        int suffixIndex = findSuffixIndex(input);
        String delimiter = extractDelimiter(input, suffixIndex);
        String numbersPart = extractNumbersPart(input, suffixIndex);
        String quote = Pattern.quote(delimiter);

        return splitAndConvert(numbersPart, quote);
    }

    private List<Integer> parseDefault(String input) {
        return splitAndConvert(input, DEFAULT_DELIMITER);
    }

    private int findSuffixIndex(String input) {
        int idx = input.indexOf(CUSTOM_SEPARATOR_SUFFIX);
        if (idx == -1) idx = input.indexOf("\\n");
        return idx;
    }

    private String extractDelimiter(String input, int suffixIndex) {
        return input.substring(CUSTOM_SEPARATOR_PREFIX.length(), suffixIndex);
    }

    private String extractNumbersPart(String input, int suffixIndex) {
        boolean escaped = input.contains("\\n");
        int suffixLen = escaped ? 2 : CUSTOM_SEPARATOR_SUFFIX.length();
        return input.substring(suffixIndex + suffixLen);
    }

    private List<Integer> splitAndConvert(String numbersPart, String delimiterRegex) {
        List<Integer> numbers = new ArrayList<>();
        String[] tokens = numbersPart.split(delimiterRegex);
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }
        return numbers;
    }
}