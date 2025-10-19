package calculator;

import calculator.controller.CalculatorController;
import calculator.input.ConsoleInput;
import calculator.output.ConsoleOutput;

public class Application {

    public static void main(String[] args) {
        ConsoleInput consoleInput = new ConsoleInput();
        ConsoleOutput consoleOutput = new ConsoleOutput();
        CalculatorController calculatorController = new CalculatorController(consoleInput, consoleOutput);

        calculatorController.run();
    }
}
