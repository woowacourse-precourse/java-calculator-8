package calculator.controller;

import calculator.model.Validator;
import calculator.view.InputView;

public class CalculatorController {
    InputView inputView = new InputView();
    Validator validator = new Validator();

    public void run() {
        try {
            String input = inputView.readInput();
            validator.validate(input);

            // 계산 로직 추가

            // 출력 로직 추가

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
