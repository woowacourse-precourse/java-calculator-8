package calculator.domain;

import java.util.Arrays;
import java.util.List;

public class SplitNumbers {

    public List<String> split(String input, String delimiter) {
        return Arrays.stream(input.split(delimiter))
                .filter(s -> !s.isEmpty())
                .toList();
    }

}
