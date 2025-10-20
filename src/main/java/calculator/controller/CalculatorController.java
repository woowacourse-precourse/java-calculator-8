package calculator.controller;

import calculator.model.Calculator;
import calculator.model.Validator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    Validator validator = new Validator();
    Calculator calculator = new Calculator();

    public void run() {
        try {
            String input = inputView.readInput();

            validator.validate(input); // 1. 기본 유효성 검사
            String[] numbers = validator.validateDelimiter(input); // 2. 구분자 유효성 검사
            validator.validateNumbers(numbers); // 3. 숫자 유효성 검사

            // 계산 로직 추가
            int result = calculator.sum(numbers);

            // 출력 로직 추가
            outputView.printResult(result);
        } catch (Exception e) {
            throw new IllegalArgumentException("유효성 검사 실패: " + e.getMessage(), e);
        }

    }
}
