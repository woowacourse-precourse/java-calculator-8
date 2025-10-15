package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringCalculator {


    public int calculate(String input) {
        int slashNIndex = input.indexOf("\\n");

        List<String> delimiter = setDefaultDelimiter();

        if (slashNIndex != -1) {
            slashNIndex += 2;
            String customDelimiter = new Extractor().extract(input, slashNIndex);
            delimiter.add(customDelimiter);
        } else {
            slashNIndex = 0;
        }

        String delimiterRegExp = getDelimiterRegExp(delimiter);

        int sum = addNumbersIfNumbersAreValid(input, slashNIndex, delimiterRegExp);

        return sum;
    }

    private int addNumbersIfNumbersAreValid(String input, int slashNIndex, String delimiterRegExp) {
        int sum = 0;
        String numbersAndDelimiters = input.substring(slashNIndex);
        List<String> list = Arrays.stream(numbersAndDelimiters.split(delimiterRegExp)).toList();
        for (String s : list) {
            int i = validateAndReturnNumber(s);
            sum += i;
        }

        return sum;
    }

    private List<String> setDefaultDelimiter() {
        List<String> delimiter = new ArrayList<>();
        delimiter.add(",");
        delimiter.add(":");
        return delimiter;
    }

    private String getDelimiterRegExp(List<String> multiDelimiters) {
        StringBuilder delimiterRegExp = new StringBuilder();

        delimiterRegExp.append("[");
        for (String delimiter : multiDelimiters) {
            delimiterRegExp.append(delimiter);
        }
        delimiterRegExp.append("]");

        return delimiterRegExp.toString();
    }

    private int validateAndReturnNumber(String s) {
        try {
            return validateNumber(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private int validateNumber(String s) {
        int pureNumber = Integer.parseInt(s);
        if (pureNumber < 0) {
            throw new IllegalArgumentException();
        }
        return pureNumber;
    }

}
