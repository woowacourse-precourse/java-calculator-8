package calculator.controller;

import calculator.domain.NumberValue;
import calculator.domain.NumberValues;
import calculator.parser.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorApp {
    private final InputView inputView;
    private final OutputView outputView;
    private final Parser parser;

    public CalculatorApp(InputView inputView,
                         OutputView outputView,
                         Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parser = parser;
    }

    public void run() {
        String input = requestInput();
        NumberValue result = addAll(input);
        displayResult(result);
    }

    private String requestInput() {
        outputView.printAddInfoGuidance();
        return inputView.readExpression();
    }

    private NumberValue addAll(String input) {
        NumberValues parsedNumbers = parser.parse(input);
        return parsedNumbers.addAll();
    }

    private void displayResult(NumberValue result) {
        outputView.printResultInfoGuidance(result);
    }
}
