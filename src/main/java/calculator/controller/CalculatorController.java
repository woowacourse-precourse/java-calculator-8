package calculator.controller;

import calculator.view.InputView;

public class CalculatorController {
    public String run() {
        InputView inputView = new InputView();

        return inputView.readInput();
    }
}
