package calculator;

import calculator.domain.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        String input = InputView.readInput();
        int result = StringCalculator.sum(input);
        OutputView.printResult(result);
    }
}