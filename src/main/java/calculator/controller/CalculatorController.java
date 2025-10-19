package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    public void run() {
        try {
            String input = InputView.inputString();
        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }
}