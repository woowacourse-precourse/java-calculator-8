package calculator.controller;

import calculator.model.StringCalculator;
import calculator.view.InputView;
import calculator.view.ResultView;
import java.math.BigDecimal;

public class Controller {

    private final StringCalculator calculator;
    private final InputParser inputParser;

    public Controller(StringCalculator calculator, InputParser inputParser) {
        this.calculator = calculator;
        this.inputParser = inputParser;
    }

    public void run() {
        String input = InputView.readInput();
        ParsedInput parsedInput = inputParser.parse(input);

        BigDecimal result = calculator.calculate(parsedInput.expression(), parsedInput.customDelimiter());

        ResultView.printResult(result);
    }
}
