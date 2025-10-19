package calculator.service;

import calculator.parser.InputParser;
import java.util.List;

public class InputService {

    public List<Integer> getNumbers(String input) {
        return InputParser.parse(input);
    }
}
