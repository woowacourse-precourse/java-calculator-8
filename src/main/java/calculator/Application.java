package calculator;

import calculator.view.InputView;

public class Application {
    public static void main(String[] args) {
        CalculatorController calculatorController = new CalculatorController(new InputView());
        calculatorController.start();
    }
}
