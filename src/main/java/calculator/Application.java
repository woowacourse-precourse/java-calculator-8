package calculator;

import calculator.Input.InputTypeDecider;
import calculator.calculator.NumberCalculator;
import calculator.view.InputView;
import calculator.view.ResultView;

public class Application {
    public static void main(String[] args) {

        InputView inputView = new InputView();
        String input = inputView.readInput();

        try {
            InputTypeDecider decider = new InputTypeDecider();
            int[] numbers = decider.processInput(input);

            int result = new NumberCalculator().sum(numbers);
            new ResultView().printResult(result);

        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
}
