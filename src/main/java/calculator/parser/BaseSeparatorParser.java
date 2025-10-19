package calculator.parser;

import java.util.List;

public class BaseSeparatorParser implements Parser {
    @Override
    public List<String> parse(String input) {
        String[] tokens = input.split(ParserConstants.BASE_SEPARATORS);
        return List.of(tokens);
    }
}
