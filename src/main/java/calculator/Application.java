package calculator;

import calculator.controller.CalculatorController;
import calculator.domain.Calculator;
import calculator.domain.impl.StringCalculator;
import calculator.view.IOHandler;
import calculator.view.impl.ConsoleIOHandler;

public class Application {
    public static void main(String[] args) {
        IOHandler ioHandler = new ConsoleIOHandler();
        Calculator calculator = new StringCalculator();

        new CalculatorController(ioHandler, calculator).run();
    }
}
