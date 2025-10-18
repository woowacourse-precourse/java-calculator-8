package controller;

import camp.nextstep.edu.missionutils.Console;
import dto.CalculatorRequest;
import domain.CalculatorService;
import view.Input;
import view.Output;

public class CalculatorController {

    private final Input input;
    private final Output output;
    private final CalculatorService calculatorService;


    //외부에서 생성 불가
    private CalculatorController(Input input, Output output, CalculatorService calculatorService) {
        this.input = input;
        this.output = output;
        this.calculatorService = calculatorService;
    }

    public static CalculatorController of(Input input, Output output, CalculatorService calculatorService) {
        return new CalculatorController(input, output, calculatorService);
    }

    public void run() {
        input.printInput();
        CalculatorRequest calculatorRequest = new CalculatorRequest(Console.readLine());
        int sum = calculatorService.calculate(calculatorRequest);
        output.printOutput(sum);
    }
}
