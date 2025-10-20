package calculator.parser;

import calculator.dto.Delimiters;

public class DefaultParser implements Parser {
    @Override
    public String[] parse(Delimiters delimiters, String input) {
        if (input.isBlank()) {
            return new String[]{"0"};
        }
        return input.split(delimiters.getDelimiterToRegex());
    }
}
