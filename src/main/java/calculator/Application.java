package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        StringParser stringParser = new StringParser();
        Calculator calculator = new Calculator();

        try {
            String input = inputView.getUserInput();
            int[] numbers = stringParser.extractNumbers(input);
            int sum = calculator.sumNumbers(numbers);
            outputView.printOutput(sum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }

    }
}
