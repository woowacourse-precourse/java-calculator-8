package calculator.parser;

import calculator.dto.Delimiters;

public class CustomParser implements Parser {
    @Override
    public String[] parse(Delimiters delimiters, String rawInput) {
        String[] split = rawInput.replaceFirst("//", "").split("\\\\n");
        delimiters.addDelimiter(split[0]);
        if (split[1].isBlank()) {
            return new String[]{"0"};
        }
        return split[1].split(delimiters.getDelimiterToRegex());
    }
}
