package calculator.controller;


import calculator.service.StringCalculatorService;

public class StringCalculatorController {

    private final StringCalculatorService stringCalculatorService;

    public StringCalculatorController(StringCalculatorService stringCalculatorService) {
        this.stringCalculatorService = stringCalculatorService;
    }

    /**
     * 입력 문자열을 계산하여 합계를 반환한다.
     *
     * @param input 계산 대상 입력 문자열
     * @return 계산된 합계
     */
    public Double calculate(String input) {
        return stringCalculatorService.calculate(input);
    }
}
