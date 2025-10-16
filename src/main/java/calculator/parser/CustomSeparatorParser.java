package calculator.parser;

import java.util.List;

public class CustomSeparatorParser implements Parser {

    @Override
    public List<String> parse(String input) {

        int delimiterIndex = input.indexOf(ParserConstants.CUSTOM_DELIMITER);

        String separator = input.substring(ParserConstants.CUSTOM_PREFIX.length(), delimiterIndex);
        String body = input.substring(delimiterIndex + ParserConstants.CUSTOM_DELIMITER.length());

        String[] tokens = body.split(separator);

        return List.of(tokens);
    }
}
