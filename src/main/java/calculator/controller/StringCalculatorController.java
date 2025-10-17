package calculator.controller;

import calculator.service.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class StringCalculatorController {

    private final InputValidator inputValidator = new InputValidator();

    public void run() {
        String input = InputView.readLine();

        try {
            inputValidator.validate(input);
            System.out.println("👉 검증 통과: 다음 단계(커스텀 구분자 or 숫자 구분 함수) 호출 예정");
        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }
}
