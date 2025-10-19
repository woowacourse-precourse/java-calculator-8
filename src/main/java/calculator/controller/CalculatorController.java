package calculator.controller;

import calculator.model.StringCalculator;
import calculator.view.InputHandler;

public class CalculatorController {
    private final InputHandler inputHandler;

    public CalculatorController(){
        this.inputHandler = new InputHandler();
    }

    public void calculate(){

        String input = inputHandler.getInput();

        StringCalculator stringCalculator = new StringCalculator(input);

        System.out.println(stringCalculator.calculate());

    }
}