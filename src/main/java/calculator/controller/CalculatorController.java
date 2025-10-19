package calculator.controller;

import calculator.domain.Numbers;
import calculator.domain.NumbersParser;
import calculator.input.ConsoleInput;
import calculator.output.ConsoleOutput;
import calculator.util.NumbersParserGenerator;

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
        NumbersParser numbersParser = NumbersParserGenerator.generate(input);
        Numbers numbers = numbersParser.parseNumbers();
        return numbers.sum();
    }
}
