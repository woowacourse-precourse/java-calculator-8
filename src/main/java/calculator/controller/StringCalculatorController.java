package calculator.controller;

import calculator.domain.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public record StringCalculatorController(StringCalculator calculator) {

    public void run() {
        String userString = InputView.getUserString();
        long result = calculator.calculateSum(userString);
        OutputView.printResult(result);
    }
}
