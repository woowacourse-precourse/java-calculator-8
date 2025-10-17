package calculator.controller;

import calculator.service.CustomDelimiterParser;
import calculator.service.CustomDelimiterParser.ParsedInput;
import calculator.service.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class StringCalculatorController {

    private final InputValidator inputValidator = new InputValidator();
    private final CustomDelimiterParser delimiterParser = new CustomDelimiterParser();

    public void run() {
        String input = InputView.readLine();

        try {
            inputValidator.validate(input);

            if (input.startsWith("//")) {
                ParsedInput parsed = delimiterParser.parse(input);
                System.out.println("커스텀 구분자 확인 완료 → 숫자 구분 함수로 전달 예정");
            } else {
                System.out.println("기본 구분자 입력 → 숫자 구분 함수로 전달 예정");
            }

        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }
}
