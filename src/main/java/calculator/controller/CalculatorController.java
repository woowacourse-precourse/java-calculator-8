package calculator.controller;

import calculator.domain.Parser;
import calculator.domain.StringCalculator;
import calculator.io.InputView;
import calculator.io.OutputView;

public class CalculatorController {

    Parser parser = new Parser();
    StringCalculator calculator = new StringCalculator(parser);

    public void run() {
        String input = InputView.read();
        int result = calculator.sum(input);
        OutputView.printResult(result);
    }

}
