package calculator;

import calculator.controller.CalculatorController;
import calculator.model.StringCalculator;
import calculator.view.InOutView;

public class Application {
    public static void main(String[] args) {
        CalculatorController calculatorController =
            new CalculatorController(new StringCalculator(), new InOutView());
        calculatorController.process();
    }
}