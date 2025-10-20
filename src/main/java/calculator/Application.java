package calculator;

import static calculator.Calculator.on;

public class Application {
    public static void main(String[] args) {
        Calculator calculator = on();
        calculator.calculate();
    }
}
