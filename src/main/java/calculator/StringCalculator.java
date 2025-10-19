package calculator;

public final class StringCalculator {

    private StringCalculator() {
    }

    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        InputParser.ParsedInput parsed = InputParser.parse(input);
        DelimiterSet delimiters = new DelimiterSet(parsed.customDelimiter);
        String[] tokens = parsed.body.split(delimiters.buildSplitRegex(), -1);
        return new NumberTokens(tokens).sum();
    }
}


