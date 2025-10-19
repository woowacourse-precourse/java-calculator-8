package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.domain.Delimiter;

public class CalculatorController {
    public void run() {
        try {
            String input = InputView.inputString();

            String delimiter = Delimiter.extract(input);
        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }
}