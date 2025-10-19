package calculator;

import calculator.domain.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Calculator calculator = new Calculator();

        outputView.displayInputPrompt();
        String input = inputView.readInput();

        int result = calculator.calculate(input);
        outputView.displayResult(result);

        inputView.close();
    }
}
