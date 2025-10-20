package calculator;

import view.InputView;

public class Application {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        String input = InputView.getInput();
        String inputWithoutWhiteSpaces = WhitespaceRemover.removeWhitespaces(input);
        int result = calculator.calculate(inputWithoutWhiteSpaces);
    }
}
