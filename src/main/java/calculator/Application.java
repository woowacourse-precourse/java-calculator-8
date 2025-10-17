package calculator;

import calculator.ui.ConsoleInputView;
import calculator.ui.ConsoleOutputView;
import calculator.ui.InputView;
import calculator.ui.OutputView;

public class Application {
    public static void main(String[] args) {
        OutputView outputView = new ConsoleOutputView();
        InputView inputView = new ConsoleInputView();

        outputView.printAddInfoGuidance();
        String input = inputView.readExpression();

        DelimiterStringParser parser = new DelimiterStringParser();
        Calculator calculator = new Calculator(parser);
        NumberValue result = calculator.addAll(input);

        outputView.printResultInfoGuidance(result);
    }
}
