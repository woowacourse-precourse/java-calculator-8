package calculator.model.parser;

import calculator.model.dto.ParsedInput;

import java.util.ArrayList;
import java.util.List;

import static calculator.constants.Delimiter.CUSTOM_SEPARATOR_PREFIX;
import static calculator.constants.Delimiter.DEFAULT_DELIMITER;

public class InputParser {

    public List<Integer> parse(String input) {
        return input.startsWith(CUSTOM_SEPARATOR_PREFIX) ? parseCustom(input) : parseDefault(input);
    }

    private List<Integer> parseCustom(String input) {
        ParsedInput parsed = CustomDelimiterExtractor.extract(input);
        String numbersPart = parsed.numbersPart();
        String delimiter = parsed.delimiter();
        return splitAndConvert(numbersPart, delimiter);
    }

    private List<Integer> parseDefault(String input) {
        return splitAndConvert(input, DEFAULT_DELIMITER);
    }

    private List<Integer> splitAndConvert(String numbersPart, String delimiterRegex) {
        List<Integer> numbers = new ArrayList<>();
        String[] tokens = numbersPart.split(delimiterRegex);
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }
        return numbers;
    }
}