package calculator.controller;

import calculator.service.StringCalculator;
import calculator.view.StringView;

public class CalculatorController {
    private final StringView stringView = new StringView();
    private final StringCalculator calculator = new StringCalculator();

    public void run() {
        try {
            String input = stringView.inputString();
            int sum = calculator.sum(input);
            stringView.printResult(sum);
        }
        // 에러 처리
        catch (IllegalArgumentException e) {
            throw e;
        }
    }

}
