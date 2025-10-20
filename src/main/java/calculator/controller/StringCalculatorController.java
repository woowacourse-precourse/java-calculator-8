package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class StringCalculatorController {

    public void run() {
        String userInput = InputView.getUserInput();
        long result = StringCalculator.calculateSum(userInput);
        OutputView.printResult(result);
    }
}