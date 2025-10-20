package calculator.controller;

import calculator.domain.Numbers;
import calculator.infrastructure.StringParser;
import calculator.view.View;

public class CalculatorController {

    private final View view;

    public CalculatorController(View view) {
        this.view = view;
    }

    public void execute() {
        Numbers numbers = Numbers.from(StringParser.from(
                view.inputNumbers()
        ));
        view.outputView(numbers.calculate());
    }
}
