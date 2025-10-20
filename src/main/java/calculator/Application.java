package calculator;

import calculator.view.InputView;

public class Application {
    public static void main(String[] args) {
        String input = InputView.readInput();

        Calculator calculator = new Calculator();
        int result = calculator.add(input);
    }
}
