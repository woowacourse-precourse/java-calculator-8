package calculator.parser;

import java.util.List;
import java.util.regex.Pattern;

public class CustomSeparatorParser implements Parser {

    @Override
    public List<String> parse(String input) {

        int delimiterIndex = input.indexOf(ParserConstants.CUSTOM_DELIMITER);

        String separator = input.substring(ParserConstants.CUSTOM_PREFIX.length(), delimiterIndex);
        String body = input.substring(delimiterIndex + ParserConstants.CUSTOM_DELIMITER.length());

        String[] tokens = body.split(Pattern.quote(separator));

        return List.of(tokens);
    }
}
