package calculator.controller;

import calculator.model.StringAddCalculator;
import calculator.view.ConsoleView;

public class CalculatorController {
    private final ConsoleView view;
    private final StringAddCalculator calculator;

    public CalculatorController(ConsoleView view) {
        this.view = view;
        this.calculator = new StringAddCalculator();
    }

    public void run() {
        String input = view.readInput();
        int sum = calculator.sum(input);
        view.printResult(sum); // ✅ 지정된 형식으로 출력
    }
}
