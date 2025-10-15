package calculator.service;


import calculator.parser.Parser;

import java.util.List;

public class SplitService {
    private final Parser baseParser;
    private final Parser customParser;

    public SplitService(Parser baseParser, Parser customParser) {
        this.baseParser = baseParser;
        this.customParser = customParser;
    }

    public List<String> split(String input) {
        if (input.startsWith("//")) {
            return customParser.parse(input);
        }
        return baseParser.parse(input);
    }
}
