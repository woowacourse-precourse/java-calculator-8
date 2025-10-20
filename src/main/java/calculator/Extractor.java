package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Extractor {

    private final Pattern delimiterPattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n).*");

    public Delimiter extractDelimiter(String input) {
        if (input.startsWith("//")) {
            return findCustomDelimiter(input);
        }
        return new Delimiter();
    }

    public List<Integer> extractNumbers(String input, Delimiter delimiter) {
        String delimiterRegex = delimiter.getDelimiterRegex();
        validateInputPattern(input, delimiterRegex);

        String numbers = extractPartOfNumbers(input);
        String[] splitNumbers = numbers.split(delimiterRegex);

        return Arrays.stream(splitNumbers)
                .filter(str -> str != null && !str.isBlank())
                .map(Integer::valueOf)
                .toList();
    }

    private String extractPartOfNumbers(String input) {
        if (input.startsWith("//")) {
            return input.substring(5);
        }
        return input;
    }

    private Delimiter findCustomDelimiter(String input) {
        validateCustomDelimiter(input);
        char delimiter = input.charAt(2);
        return new Delimiter(String.valueOf(delimiter));
    }

    private void validateInputPattern(String input, String delimiterRegex) {
        Pattern inputPattern = Pattern.compile("(//[^\\da-zA-Z가-힣]\\\\n)?([0-9]+(" + delimiterRegex + "[0-9]+)*)?");
        if (inputPattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }

    private void validateCustomDelimiter(String input) {
        if (delimiterPattern.matcher(input).matches()) {
            return;
        }
        throw new IllegalArgumentException();
    }
}
