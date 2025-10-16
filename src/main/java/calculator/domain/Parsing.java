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
    private final String customDelimiter = "//(.)\n";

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
        Pattern delimiter = Pattern.compile(customDelimiter);
        Matcher matcher = delimiter.matcher(stringToBeConverted);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}