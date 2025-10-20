package calculator.controller;

import calculator.service.DigitSum;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final DigitSum calculator;

    public CalculatorController(InputView inputView, OutputView outputView, DigitSum calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        outputView.printInputPrompt();

        String input = inputView.input();
        String replace = input.replace("\\n", " \n");

        int sum = calculator.sum(replace);
        outputView.printResult(sum);
    }
}
