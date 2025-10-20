package calculator.controller;

import calculator.service.CalculatorService;
import calculator.util.ConsoleIO;

public class CalculatorController {

    public static void run() {
        ConsoleIO.print("덧셈할 문자열을 입력해 주세요.");
        String input = ConsoleIO.read();

        try {
            int result = CalculatorService.calculate(input);
            ConsoleIO.print("결과 : " + result);
        } catch (IllegalArgumentException e) {
            ConsoleIO.print("에러: " + e.getMessage());
            throw e;
        }
    }
}