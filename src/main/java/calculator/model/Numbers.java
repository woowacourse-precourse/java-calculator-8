package calculator.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Numbers {

    private NumberList numberList;
    private List<String> delimiters = new ArrayList<>(List.of(",", ":"));

    public NumberList numberStringToIntegerList(String numberString) {

        if (numberString.startsWith("//")) {
            String customDelimiter = extractCustomDelimiter(numberString);
            delimiters.add(customDelimiter);

            numberString = numberString.substring(numberString.indexOf("\\n") + 2);
        }

        numberList = splitByDelimiter(numberString, delimiters);

        return numberList;
    }

    private String extractCustomDelimiter(String numberString) {
        List<String> customDelimiterList = new ArrayList<>();

        for (int i = 2; i < numberString.length(); i++) {
            if (numberString.charAt(i) == '\\' && i + 1 < numberString.length() && numberString.charAt(i + 1) == 'n') {
                break;
            }
            customDelimiterList.add(String.valueOf(numberString.charAt(i)));
        }

        return String.join("", customDelimiterList);
    }

    private NumberList splitByDelimiter(String inputString, List<String> delimiters) {
        String delimiterRegex = delimiters.stream()
            .map(Pattern::quote)
            .collect(Collectors.joining("|"));

        return (NumberList) Arrays.stream(inputString.split(delimiterRegex))
            .filter(s -> !s.isEmpty())
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    }

}
