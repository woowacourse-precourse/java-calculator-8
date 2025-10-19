package calculator;

public class Calculator {
    private final Calculation calculation;
    private final CustomDelimiterParser customDelimiterParser;

    public Calculator() {
        this.calculation = new Calculation();
        this.customDelimiterParser = new CustomDelimiterParser();
    }

    public int calculate(String input) {
        String[] tokens = customDelimiterParser.parse(input);
        return calculation.sum(tokens);
    }
}
