package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        StringParser stringParser = new StringParser();

        try {
            String input = inputView.getUserInput();
            int[] numbers = stringParser.extractNumbers(input);
            int sum = sumNumbers(numbers);
            outputView.printOutput(sum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }

    }

    private static int sumNumbers(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

}
