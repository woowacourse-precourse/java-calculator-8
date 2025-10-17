package calculator.parser;

import calculator.dto.Delimiters;

public class DefaultParser implements Parser {
    @Override
    public String[] parse(Delimiters delimiters, String input) {
        return input.split(delimiters.getDelimiterToRegex());
    }
}
