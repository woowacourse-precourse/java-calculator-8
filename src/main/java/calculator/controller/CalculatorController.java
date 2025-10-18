package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.Input;
import calculator.view.Output;

public class CalculatorController {
    private final Input input;
    private final Output output;

    public CalculatorController(Input input, Output output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        String inputValue = input.readInput();
        Calculator calculator = new Calculator(inputValue);
        int sum = calculator.sum();
        output.printResult(sum);
    }
}
