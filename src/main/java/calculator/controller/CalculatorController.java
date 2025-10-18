package calculator.controller;

import calculator.service.StringCalculator;
import calculator.view.StringView;

public class CalculatorController {
    private final StringView stringView = new StringView();
    private final StringCalculator calculator = new StringCalculator();

    public void run() {
        String input = stringView.inputString();
        int sum = calculator.sum(input);
        stringView.printResult(sum);
    }

}
