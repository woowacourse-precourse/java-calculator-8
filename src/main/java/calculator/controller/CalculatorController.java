package calculator.controller;

import calculator.domain.Delimiter;
import calculator.domain.Numbers;
import calculator.input.ConsoleInput;
import calculator.output.ConsoleOutput;
import calculator.util.DelimiterParser;

public class CalculatorController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;

    public CalculatorController(ConsoleInput consoleInput, ConsoleOutput consoleOutput) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
    }

    public void run() {
        String input = printEnterOperands();

        int result = calculate(input);

        consoleOutput.printResult(result);
    }

    private String printEnterOperands() {
        consoleOutput.printEnterOperands();
        return consoleInput.readOperands();
    }

    private int calculate(String input) {
        Delimiter delimiter = DelimiterParser.parseDelimiter(input);
        Numbers numbers = delimiter.parseNumbers();
        return numbers.sum();
    }
}
