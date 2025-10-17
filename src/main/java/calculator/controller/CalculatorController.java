package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.domain.NumberParser;
import calculator.domain.Calculator;

import java.util.List;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final NumberParser numberParser;
    private final Calculator calculator;

    public CalculatorController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.numberParser = new NumberParser();
        this.calculator = new Calculator();
    }

    public void run() {
        try {
            String input = inputView.readInput();
            List<Integer> numbers = numberParser.parse(input);
            int result = calculator.add(numbers);
            outputView.printResult(result);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw  e;
        }
    }
}
