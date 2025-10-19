package calculator.controller;

import calculator.service.CalculatorService;
import calculator.service.SplitService;
import calculator.view.ConsoleInput;
import calculator.view.ConsoleOutput;

import java.util.List;

public class CalculatorController {

    private final ConsoleInput consoleInput;
    private final SplitService splitService;
    private final CalculatorService calculatorService;
    private final ConsoleOutput consoleOutput;

    public CalculatorController(ConsoleInput consoleInput, SplitService splitService, CalculatorService calculatorService, ConsoleOutput consoleOutput) {
        this.consoleInput = consoleInput;
        this.splitService = splitService;
        this.calculatorService = calculatorService;
        this.consoleOutput = consoleOutput;
    }

    public void run() {
        String input = consoleInput.getInput();
        List<String> tokens = splitService.split(input);
        Long result = calculatorService.calculate(tokens);
        consoleOutput.printResult(result);
    }

}
