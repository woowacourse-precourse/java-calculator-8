package calculator.service;


import calculator.domain.Expression;
import calculator.domain.Numbers;
import calculator.parser.NumberParser;

public class StringAdditionCalculator {

    private final NumberParser numberParser;

    public StringAdditionCalculator(NumberParser numberParser) {
        this.numberParser = numberParser;
    }

    public String apply(String input) {
        Expression expression = Expression.of(input);
        Numbers numbers = numberParser.parse(expression);
        return String.valueOf(numbers.sum());
    }

}
