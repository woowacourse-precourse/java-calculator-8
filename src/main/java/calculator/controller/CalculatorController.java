package calculator.controller;

import calculator.service.CalculatorService;
import calculator.utils.InputValidator;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class CalculatorController {

    private final CalculatorService calculatorService;
    private final InputValidator inputValidator;

    public CalculatorController(CalculatorService calculatorService, InputValidator inputValidator){
        this.calculatorService = calculatorService;
        this.inputValidator = inputValidator;
    }

    public void calculate(){
        String input = readLine();
        inputValidator.validateInput(input);
        calculatorService.calculate(input);
    }

}
