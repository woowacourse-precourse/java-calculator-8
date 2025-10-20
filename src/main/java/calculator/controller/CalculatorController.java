package calculator.controller;

import calculator.service.StringCalculatorService;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final StringCalculatorService service;

    public CalculatorController(InputView inputView, OutputView outputView, StringCalculatorService service) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.service = service;
    }

    public void run() {
        outputView.printPrompt();
        String input = inputView.readLine();
        input = input.replace("\\n", "\n");
        int sum = service.add(input);
        outputView.printResult(sum);
    }
}
