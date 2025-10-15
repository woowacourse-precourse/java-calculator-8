package calculator;

import calculator.util.Splitter;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Splitter splitter = new Splitter();
        String s = inputView.inputValue();
        int[] numbers = splitter.separate(s);
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        outputView.printResult(sum);
    }
}
