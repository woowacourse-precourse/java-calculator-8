package calculator.controller;

import calculator.domain.Calculator;
import calculator.parser.StringParser;
import calculator.view.CalculatorView;
import java.util.List;

public class CalculatorController {
    private final CalculatorView view;

    public CalculatorController(CalculatorView view) {
        this.view = view;
    }

    public void process() {
        String input = view.readInput();
        System.out.println(input);
        List<Integer> numbers = StringParser.parse(input);
        Calculator calculator = new Calculator(numbers);
        view.printResult(calculator.getResult());
    }
}
