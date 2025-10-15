package calculator.parser;

import java.util.Arrays;
import java.util.List;

public class BaseSeparatorParser implements Parser {
    @Override
    public List<String> parse(String input) {
        String[] tokens = input.split("[,:]");
        return Arrays.stream(tokens).toList();
    }
}
