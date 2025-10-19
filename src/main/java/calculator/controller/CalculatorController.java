package calculator.controller;

import calculator.domain.StringCalculator;
import  calculator.view.InputView;
import  calculator.view.OutputView;

public class CalculatorController {
    public void run() {
        String input = InputView.readLine();
        int result = new StringCalculator().add(input);
        OutputView.printResult(result);
    }
}
