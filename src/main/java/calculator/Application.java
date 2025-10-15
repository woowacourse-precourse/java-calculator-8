package calculator;

import calculator.controller.CalculatorController;
import calculator.view.impl.ConsoleIOHandler;

public class Application {
    public static void main(String[] args) {
        new CalculatorController(new ConsoleIOHandler()).run();
    }
}