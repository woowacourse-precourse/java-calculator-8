package calculator.controller;

import calculator.Valid.DelimiterFormatValid;
import calculator.Valid.NumberFormatValid;
import calculator.service.CalculatorService;
import camp.nextstep.edu.missionutils.Console;

public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    public void run(){
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String read = Console.readLine();
        long result = calculatorService.getSum(read);

        System.out.println("결과 : " + result);
    }
}
