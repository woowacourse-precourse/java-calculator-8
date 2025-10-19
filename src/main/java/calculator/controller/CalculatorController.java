package calculator.controller;

import calculator.model.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

/**
 * controller : 유스케이스 흐름 제어
 */
public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        try {
            outputView.printPrompt();
            String raw = inputView.readRaw();
            int result = StringAddCalculator.add(raw);
            outputView.printResult(result);

        } catch (IllegalArgumentException e) {
            // 예외 발생 후 종료
            throw e;
        }
    }
}
