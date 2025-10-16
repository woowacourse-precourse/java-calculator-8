package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Parsing {
    private final String stringToBeConverted;

    public Parsing(String inputString) {
        stringToBeConverted = inputString;
    }

    public Numbers parsingString() {
        List<Integer> numbers = new ArrayList<>();
        if (stringToBeConverted.isEmpty() == true) {
            numbers.add(0);
        }
        return new Numbers(numbers);
    }
}
