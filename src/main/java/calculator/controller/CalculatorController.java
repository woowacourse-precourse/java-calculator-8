package calculator.controller;

import calculator.model.StringCalculator;
import calculator.view.InputHandler;
import calculator.view.OutputHandler;

public class CalculatorController {
    private final InputHandler inputHandler;
    private OutputHandler outputHandler;
    private int result;

    public CalculatorController(){
        this.inputHandler = new InputHandler();
        this.outputHandler = new OutputHandler();
    }

    public void calculate(){

        String input = inputHandler.getInput();

        StringCalculator stringCalculator = new StringCalculator(input);

        result = stringCalculator.calculate();

        outputHandler.printResult(result);

    }
}