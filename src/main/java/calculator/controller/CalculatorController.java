package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.domain.Delimiter;
import calculator.domain.Calculator;

public class CalculatorController {
    public void run() {
        try {
            String input = InputView.inputString();

            String delimiter = Delimiter.extract(input);
            int result = Calculator.calculate(delimiter, input);

            OutputView.printResult(result);
        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
            throw e;
        }
    }
}