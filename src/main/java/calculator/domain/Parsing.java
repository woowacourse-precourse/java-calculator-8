package calculator.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Parsing {
    private final String stringToBeConverted;

    public Parsing(String inputString) {
        stringToBeConverted = inputString;
    }

    public Numbers parsingString() {
        List<Integer> numbers = new ArrayList<>();
        if (stringToBeConverted.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }
        return null;
    }
}