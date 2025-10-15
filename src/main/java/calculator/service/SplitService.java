package calculator.service;


import calculator.parser.Parser;
import calculator.parser.ParserConstants;

import java.util.List;

public class SplitService {
    private final Parser baseParser;
    private final Parser customParser;

    public SplitService(Parser baseParser, Parser customParser) {
        this.baseParser = baseParser;
        this.customParser = customParser;
    }

    public List<String> split(String input) {
        if (input.startsWith(ParserConstants.CUSTOM_PREFIX)) {
            return customParser.parse(input);
        }
        return baseParser.parse(input);
    }
}
