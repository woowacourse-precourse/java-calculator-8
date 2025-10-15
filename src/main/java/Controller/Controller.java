package Controller;

import View.InputView;
import View.OutputView;
import Model.Calculator;

public class Controller {
    public static void run() {
        OutputView.printStartMessage();
        String input = InputView.readInputString();
        int result = Calculator.add(input);
        OutputView.printResult(result);
        OutputView.printEndMessage();
    }
}
