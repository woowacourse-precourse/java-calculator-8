package calculator;

import view.InputView;

public class Application {
    public static void main(String[] args) {
        String input = InputView.getInput();
        String inputWithoutWhiteSpaces = WhitespaceRemover.removeWhitespaces(input);
    }
}
