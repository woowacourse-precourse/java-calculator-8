package calculator;

import calculator.parser.DelimiterParser;
import calculator.parser.NumberParser;

public class StringCalculator {

    private final DelimiterParser delimiterParser;
    private final NumberParser numberParser;

    public StringCalculator() {
        this.delimiterParser = new DelimiterParser();
        this.numberParser = new NumberParser();
    }

    public int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        input = input.replace("\\n", "\n");

        DelimiterParser.ParseResult parseResult = delimiterParser.parse(input);
        String[] numbers = parseResult.numberString().split(parseResult.delimiter(), -1);

        return sum(numbers);
    }

    private int sum(String[] numbers) {
        int result = 0;
        for (String number : numbers) {
            int num = numberParser.parse(number.trim());
            try {
                result = Math.addExact(result, num);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("합계가 Integer 범위를 초과했습니다");
            }
        }
        return result;
    }
}
