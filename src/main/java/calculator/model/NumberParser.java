package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class NumberParser {

    public static NumberList parseInputString(String inputString, Delimiter delimiter) {
        String delimiterRegex = delimiter.stream()
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));

        List<Integer> numberList = Arrays.stream(inputString.split(delimiterRegex))
            .filter(s -> !s.isEmpty())
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        return new NumberList(numberList);
    }
}
