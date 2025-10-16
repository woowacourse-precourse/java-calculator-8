package calculator.domain;

import java.util.Collections;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class Parsing {
    private final String stringToBeConverted;

    public Parsing(String inputString) {
        stringToBeConverted = inputString;
    }

    public Numbers parsingString() {
        if (stringToBeConverted.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }

        String[] arrayForSplit = stringToBeConverted.split(",");
        List<Integer> numbersAfterSplit = Arrays.stream(arrayForSplit)
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        return new Numbers(numbersAfterSplit);
    }
}