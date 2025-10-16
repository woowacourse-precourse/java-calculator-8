package calculator;

public class Application {

    public static void main(String[] args) {
        CalculatorRunner stringAdditionCalculator = CalculatorFactory.createRunner();
        stringAdditionCalculator.run();
    }
}
