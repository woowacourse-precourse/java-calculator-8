package calculator;

import static calculator.constants.OutputViewMessage.ADD_INFO_GUIDANCE;
import static calculator.constants.OutputViewMessage.RESULT_INFO_GUIDANCE;

import calculator.ui.ConsoleInputView;
import calculator.ui.InputView;

public class Application {
    public static void main(String[] args) {
        System.out.println(ADD_INFO_GUIDANCE.getMessage());
        InputView inputView = new ConsoleInputView();
        String input = inputView.readExpression();

        Calculator calculator = new Calculator();
        NumberValue result = calculator.addAll(input);

        System.out.println(RESULT_INFO_GUIDANCE.getMessage() + result);
    }
}
