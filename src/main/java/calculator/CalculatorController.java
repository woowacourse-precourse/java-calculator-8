package calculator;

import calculator.view.InputView;

public class CalculatorController {

    private final InputView inputView;

    public CalculatorController(InputView inputView) {
        this.inputView = inputView;
    }

    public void start() {
        String input = inputView.getInput();
        System.out.println(input);
    }
}
