package calculator.controller;

import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        // 사용자 문자열 입력 받기
        String inputString = inputView.inputString();

        // TODO 계산기 기능 구현
        int result = 0;

        // 결과 출력
        outputView.printResultMessage(result);
    }
}
