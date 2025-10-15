package calculator;

import calculator.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Splitter splitter = new Splitter();
        String s = inputView.inputValue();
        String[] arr = splitter.splitWithSeparator(s);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
