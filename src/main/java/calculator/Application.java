package calculator;

import calculator.controller.CalculatorController;
import calculator.service.CalculatorService;
import calculator.util.ConsoleIO;

public class Application {
    public static void main(String[] args) {
        ConsoleIO io = new ConsoleIO();
        CalculatorService calculatorService = new CalculatorService();
        CalculatorController controller = new CalculatorController(io, calculatorService);

        controller.run();
    }
}