package calculator.controller;

import calculator.service.Add;
import calculator.view.Input;
import calculator.view.Output;

public class CalculatorController {
    private final Input input = new Input();
    private final Output output = new Output();
    private final Add service = new Add();

    public void run() {
        String expr = input.readExpression();
        int sum = service.add(expr);
        output.printResult(sum);
    }
}

