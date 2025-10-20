package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;


public class Application {
    public static void main(String[] args) {
        String input = InputView.readInput();

        Calculator calculator = new Calculator();
        int result = calculator.add(input);

        OutputView.printResult(result);

    }
}
