package calculator.service;

import calculator.parser.InputParser;
import java.util.List;

public class StringService {

    public List<Integer> getNumbersFromString(String input) {
        return InputParser.parse(input);
    }
}
