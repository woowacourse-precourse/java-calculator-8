package calculator;

import calculator.controller.CalculatorController;
import calculator.view.CalculatorView;

public class Application {
    public static void main(String[] args) {
        new CalculatorController(new CalculatorView()).run();
    }
}
