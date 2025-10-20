package calculator.controller;

import calculator.model.NumberParser;
import calculator.model.Numbers;
import calculator.model.Separator;
import calculator.model.SeparatorFactory;
import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.view.UserInput;

public class StringCalculatorController {
    public void run() {
        UserInput userInput = InputView.startCaclulator();
        String input = userInput.proceed();
        Separator separator = SeparatorFactory.createSeparator(input);
        Numbers numbers = NumberParser.parse(input, separator);
        int result = numbers.sum();
        OutputView.printResult(result);
    }
}
