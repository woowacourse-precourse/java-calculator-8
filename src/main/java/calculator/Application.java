package calculator;

import calculator.controller.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        StringAddCalculator stringAddCalculator = new StringAddCalculator(new InputView(), new OutputView());
        stringAddCalculator.run();
    }
}
