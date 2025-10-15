package calculator;

import calculator.controller.CalculatorController;
import calculator.service.CalculatorService;
import calculator.service.StringService;
import calculator.view.CalculatorView;

public class Application {
    public static void main(String[] args) {
        new CalculatorController(new CalculatorView(), new StringService(), new CalculatorService()).run();
    }
}
