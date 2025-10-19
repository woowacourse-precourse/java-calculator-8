package calculator.controller;

import calculator.view.*;

public class CalculatorController {

    public void run() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        String input = inputView.ReadInput();

        int result = 0; // 임시 초기화

        outputView.printResult(result);
    }
}
