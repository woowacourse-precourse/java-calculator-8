package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    public void run(){
        InputView input = new InputView();
        OutputView output = new OutputView();

        String inputString = input.readInput();

        Calculator calculator = new Calculator(inputString);
        int result = calculator.sum();

        output.printResult(result);
    }
}
