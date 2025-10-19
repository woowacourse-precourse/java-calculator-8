package calculator;

import calculator.controller.CalculatorController;
import calculator.service.CalculatorService;
import calculator.service.InputService;
import calculator.view.CalculatorView;

public class Application {
    public static void main(String[] args) {
        CalculatorView view = new CalculatorView();
        CalculatorService calculatorService = new CalculatorService();
        InputService inputService = new InputService();
        CalculatorController controller = new CalculatorController(view, calculatorService, inputService);

        controller.run();
    }
}
