package calculator;

import calculator.controller.CalculatorController;
import calculator.model.core.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        StringAddCalculator calculator = new StringAddCalculator();

        CalculatorController controller = new CalculatorController(inputView, outputView, calculator);
        controller.run();
    }
}
