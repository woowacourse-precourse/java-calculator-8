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
        int sum = 0;
        for (String token : tokens.values()) {

            if (token.isEmpty()) {
                throw new IllegalArgumentException("숫자 토큰이 비어있습니다.");
            }
            if (!token.chars().allMatch(Character::isDigit)) {
                throw new IllegalArgumentException("숫자만 입력 가능합니다: " + token);
            }

            int value = Integer.parseInt(token);
            if (value <= 0) {
                throw new IllegalArgumentException("양수만 허용합니다: " + value);
            }
            sum += value;
        }
        return sum;
    }
}
