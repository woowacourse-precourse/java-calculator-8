package calculator.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Numbers {

    private List<Integer> numberList;
    private List<String> delimiters = new ArrayList<>(List.of(",", ":"));

    public List<Integer> numberStringToIntegerList(String numberString) {

        numberList = splitByDelimiter(numberString, delimiters);

        return numberList;
    }

    private List<Integer> splitByDelimiter(String inputString, List<String> delimiters) {
        String delimiterRegex = delimiters.stream()
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));

        return Arrays.stream(inputString.split(delimiterRegex))
            .filter(s -> !s.isEmpty())
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    }

}
