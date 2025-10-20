package calculator.controller;

import calculator.processor.CalculateProcessor;
import calculator.processor.InputProcessor;
import calculator.view.OutputView;

import java.util.List;

public class CalculatorController {

    private final InputProcessor inputProcessor;
    private final CalculateProcessor calculateProcessor;

    public CalculatorController() {
        this.inputProcessor = new InputProcessor();
        this.calculateProcessor = new CalculateProcessor();
    }

    public void calculate() {
        try {
            List<Integer> numbers = inputProcessor.process();

            System.out.println(OutputView.printOutput(calculateProcessor.calculate(numbers)));
        } catch (IllegalArgumentException e) {
            System.out.println(OutputView.printErrorMessage(e.getMessage()));

            throw e;
        }
    }
}
