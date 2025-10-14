package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class StringCalculatorController {

    public void run() {
        String userString = InputView.getUserString();
        long result = new StringCalculator().sum(userString);
        OutputView.printResult(result);
    }
}
