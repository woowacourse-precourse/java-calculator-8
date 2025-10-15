package calculator.controller;

import calculator.domain.Operands;
import calculator.input.ConsoleInput;
import calculator.output.ConsoleOutput;

public class CalculatorController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;

    public CalculatorController(ConsoleInput consoleInput, ConsoleOutput consoleOutput) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
    }

    public void run() {
        String input = printEnterOperands();
    }

    public String printEnterOperands() {
        consoleOutput.printEnterOperands();
        return consoleInput.readOperands();
    }
}
