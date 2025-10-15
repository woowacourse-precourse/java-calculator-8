package calculator;

public class CalculatorFactory {
    public static CalculatorRunner createRunner() {
        NumberParser numberParser = new NumberParser();
        StringAdditionCalculator calculator = new StringAdditionCalculator(numberParser);
        return new CalculatorRunner(calculator);
    }
}
