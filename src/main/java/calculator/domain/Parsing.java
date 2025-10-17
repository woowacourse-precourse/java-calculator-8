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
    private final String DEFAULT_DELIMITER = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    public Parsing(String inputString) {
        stringToBeConverted = inputString;
    }

    public Numbers parsingString() {
        if (stringToBeConverted.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }

        List<Integer> numbersAfterSplit = Arrays.stream(stringToBeConverted.split(DEFAULT_DELIMITER))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return new Numbers(numbersAfterSplit);
    }

    public String recognizeCustomDelimiter() {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(stringToBeConverted);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public Numbers parsingCustomDelimiter() {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(stringToBeConverted);
        String customDelimiter = null;
        String stringAfterDelimiter = null;
        if (matcher.find()) {
            customDelimiter = matcher.group(1);
            stringAfterDelimiter = matcher.group(2);
        }
        List<Integer> numbersAfterSplit = Arrays.stream(stringAfterDelimiter.split(customDelimiter))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return new Numbers(numbersAfterSplit);
    }

    public Numbers parsingAnyDelimiter() {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(stringToBeConverted);
        StringBuilder delimiter = new StringBuilder();
        String stringAfterDelimiter = null;
        delimiter.append("[,:");

        if (matcher.find()) {
            delimiter.append(matcher.group(1)).append("]");
            stringAfterDelimiter = matcher.group(2);
        }

        List<Integer> numbersAfterSplit = Arrays.stream(stringAfterDelimiter.split(delimiter.toString()))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return new Numbers(numbersAfterSplit);
    }
}