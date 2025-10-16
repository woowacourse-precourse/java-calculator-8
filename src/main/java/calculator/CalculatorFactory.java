package calculator;

import calculator.parser.NumberParser;
import calculator.service.StringAdditionCalculator;

public class CalculatorFactory {

    public static CalculatorRunner createRunner() {
        NumberParser numberParser = new NumberParser();
        StringAdditionCalculator calculator = new StringAdditionCalculator(numberParser);
        return new CalculatorRunner(calculator);
    }
}
