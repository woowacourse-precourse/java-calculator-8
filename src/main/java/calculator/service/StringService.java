package calculator.service;

import java.util.Arrays;
import java.util.List;

public class StringService {

    private static final String DEFAULT_DELIMITER = ",|:";

    public List<Integer> getNumbersFromString(String input) {
        String delimiter = DEFAULT_DELIMITER;

        return Arrays
                .stream(input.split(delimiter))
                .map(Integer::parseInt)
                .toList();
    }
}
