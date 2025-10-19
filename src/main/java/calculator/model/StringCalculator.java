package calculator.model;

public class StringCalculator {

    private final DelimiterParser parser;

    public StringCalculator() {
        this.parser = new DelimiterParser();
    }

    public int calculate(String input) {
        String[] tokens = parser.parse(input);

        if (tokens.length == 0) {
            return 0;
        }

        return sum(tokens);
    }

    private int sum(String[] tokens) {
        int result = 0;
        for (String token : tokens) {
            int number = convertToNumber(token.trim());
            result += number;
        }
        return result;
    }

    private int convertToNumber(String str) {
        return Integer.parseInt(str);
    }
}
