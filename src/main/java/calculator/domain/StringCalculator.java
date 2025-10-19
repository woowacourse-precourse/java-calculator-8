package calculator.domain;

public class StringCalculator implements Calculator {

    private final DelimiterExtractor delimiterExtractor = new DelimiterExtractor();
    private final ExpressionTokenizer tokenizer = new ExpressionTokenizer();

    @Override
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        DelimiterExtraction extraction = delimiterExtractor.extract(input);
        DelimiterRule rule = extraction.rule();
        ExpressionTokens tokens = tokenizer.tokenize(extraction.expression(), rule);
        Numbers numbers = Numbers.fromTokens(tokens.values());
        return numbers.sum();
    }
}
