package calculator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class NumberExtractor {

    private static final String REGEX_JOIN_STRING = "|";
    private static final String REGEX_PREFIX = "(";
    private static final String REGEX_SUFFIX = ")";

    private final NumberValidator numberValidator = new NumberValidator();

    public List<Integer> extract(ExtractedResult extractedResult) {
        String numberString = extractedResult.getNumberString();
        Set<String> delimiters = extractedResult.getDelimiters();

        String delimiterRegex = makeDelimiterRegex(delimiters);

        numberValidator.validate(numberString, delimiterRegex);

        return splitNumbers(numberString, delimiterRegex);
    }

    private String makeDelimiterRegex(Set<String> delimiters) {
        String joinedDelimiters = delimiters.stream()
                .map(Pattern::quote)
                .sorted(Comparator.comparingInt(String::length).reversed())
                .collect(Collectors.joining(REGEX_JOIN_STRING));

        return wrapDelimiterToRegex(joinedDelimiters);
    }

    private List<Integer> splitNumbers(String numberString, String delimiterRegex) {
        return Arrays.stream(numberString.split(delimiterRegex))
                .map(s -> s.isEmpty() ? 0 : Integer.parseInt(s))
                .toList();
    }

    private String wrapDelimiterToRegex(String joinedDelimiters) {
        return REGEX_PREFIX + joinedDelimiters + REGEX_SUFFIX;
    }
}
