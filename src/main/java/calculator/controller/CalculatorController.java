package calculator.controller;

import calculator.model.StringAddCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final StringAddCalculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, StringAddCalculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run() {
        // 사용자 문자열 입력 받기
        String input = inputView.inputString();

        // TODO 계산기 기능 구현
        int result = calculator.calculate(input);

        // 결과 출력
        outputView.printResultMessage(result);
    }
}
