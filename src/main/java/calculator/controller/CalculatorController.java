package calculator.controller;

import calculator.service.CalculatorService;
import calculator.util.ConsoleIO;

public class CalculatorController {

    private final ConsoleIO io;
    private final CalculatorService calculatorService;

    public CalculatorController(ConsoleIO io, CalculatorService calculatorService) {
        this.io = io;
        this.calculatorService = calculatorService;
    }

    public void run() {
        io.print("덧셈할 문자열을 입력해 주세요.");
        String input = io.read();

        try {
            int result = calculatorService.calculate(input);
            io.print("결과 : " + result);
        } catch (IllegalArgumentException e) {
            io.print("에러: " + e.getMessage());
            throw e; // System.exit() 금지
        }
    }
}