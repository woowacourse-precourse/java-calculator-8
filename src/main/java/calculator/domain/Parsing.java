package calculator.domain;

import java.util.Collections;

public class Parsing {
    private final String stringToBeConverted;

    public Parsing(String inputString) {
        stringToBeConverted = inputString;
    }

    public Numbers parsingString() {
        if (stringToBeConverted.isEmpty()) {
            return new Numbers(Collections.emptyList());
        }
        return null;
    }
}