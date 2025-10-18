package calculator.controller;

import calculator.model.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Controller {
    public void run() {
        String input = InputView.getInput();

        Calculator calculator = new Calculator();
        int result = calculator.calculate(input);

        OutputView.printOutput(result);
    }
}
