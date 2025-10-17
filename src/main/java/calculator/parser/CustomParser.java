package calculator.parser;

import calculator.dto.Delimiters;

public class CustomParser implements Parser {
    @Override
    public String[] parse(Delimiters delimiters, String rawInput) {
        String[] split = rawInput.replaceFirst("//", "")
                .split("\\\\n");
        delimiters.addDelimiter(split[0]);
        String input = split[1];
        return input.split(delimiters.getDelimiterToRegex());
    }
}
