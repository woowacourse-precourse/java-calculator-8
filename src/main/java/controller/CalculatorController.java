package controller;

import camp.nextstep.edu.missionutils.Console;
import dto.CalculatorRequest;
import service.CalculatorService;
import view.ConsoleInput;
import view.ConsoleOutput;
import view.Input;
import view.Output;

public class CalculatorController {

    private final Input input;
    private final Output output;
    private final CalculatorService calculatorService;


    public CalculatorController(Input input, Output output, CalculatorService calculatorService) {
        this.input = input;
        this.output = output;
        this.calculatorService = calculatorService;
    }

    public void run() {


        input.printInput();
        CalculatorRequest calculatorRequest = new CalculatorRequest(Console.readLine());
        int sum = calculatorService.calculate(calculatorRequest);
        output.printOutput(sum);
    }
}
