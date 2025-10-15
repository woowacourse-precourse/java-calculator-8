package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Splitter splitter = new Splitter();
        String s = inputView.inputValue();
        String[] arr = splitter.splitWithSeparator(s);
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += Integer.parseInt(arr[i]);
        }

        outputView.printResult(sum);
    }
}
