package calculator.domain;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Parsing {
    private final String stringToBeConverted;
    private final String DEFAULT_DELIMITER = "[,:]";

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
}