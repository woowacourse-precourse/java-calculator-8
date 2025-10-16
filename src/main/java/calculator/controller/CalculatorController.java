package calculator.controller;

import calculator.service.StringCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

/*
 * 사용자 흐름 제어
 * 1. 안내 문구 출력
 * 2. 사용자 입력 읽기
 * 3. 계산 서비스 호출
 * 4. 결과 출력
 */
public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final StringCalculator stringCalculator;

    public CalculatorController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.stringCalculator = new StringCalculator();
    }

    public void run() {
        outputView.printPrompt();
        // 한 줄 입력을 읽어 그대로 서비스에 전달한다.
        // 커스텀 구분자가 포함된 경우("//x\n...")는 서비스에서 정규화 및 처리한다.
        String input = inputView.readExpression();
        int result = stringCalculator.calculate(input);
        outputView.printResult(result);
    }
}


