package calculator.domain;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Parsing {
    private final String stringToBeConverted;
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");
    private static final Pattern INVALID_PATTERN = Pattern.compile("[^0-9:,]");

    public Parsing(String inputString) {
        validate(inputString);
        stringToBeConverted = inputString;
    }

    private void validate(String inputString) throws IllegalArgumentException {
        Matcher matcher = INVALID_PATTERN.matcher(inputString);
        boolean isFound = matcher.find();
        System.out.println(isFound);
        if (isFound) {
            throw new IllegalArgumentException();
        }
    }

    public Numbers parsingString() {
        if (stringToBeConverted.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }

        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(stringToBeConverted);
        StringBuilder delimiter = new StringBuilder();
        String parsableString = stringToBeConverted;
        delimiter.append("[,:");

        if (matcher.find()) {
            delimiter.append(matcher.group(1));
            parsableString = matcher.group(2);
        }

        delimiter.append("]");

        List<Integer> numbersAfterSplit = Arrays.stream(parsableString.split(delimiter.toString()))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return new Numbers(numbersAfterSplit);
    }
}