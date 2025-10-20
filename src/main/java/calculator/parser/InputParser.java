package calculator.parser;

import calculator.parser.util.CustomDelimiterParser;
import calculator.parser.util.Tokenizer;
import calculator.parser.util.TokensToIntConverter;

import java.util.List;

public class InputParser {
    private final CustomDelimiterParser customDelimiterParser;
    private final Tokenizer tokenizer;
    private final TokensToIntConverter tokensToIntConverter;

    public InputParser(String defaultDelimiter, String customDelimiterPrefix, String customDelimiterSuffix) {
        this.customDelimiterParser = new CustomDelimiterParser(customDelimiterPrefix, customDelimiterSuffix);
        this.tokenizer = new Tokenizer(defaultDelimiter, customDelimiterPrefix, customDelimiterSuffix);
        this.tokensToIntConverter = new TokensToIntConverter();
    }

    public List<Integer> parse(String input) {
        List<Character> cusomDelimiters = customDelimiterParser.getDelimiters(input);
        List<String> tokens = tokenizer.tokenize(input, cusomDelimiters);
        return tokensToIntConverter.covertToInt(tokens);
    }
}
