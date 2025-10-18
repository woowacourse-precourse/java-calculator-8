package calculator.controller;

import calculator.model.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final Calculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, Calculator calculator){
        this.inputView = inputView;
        this.outputView = outputView;
        this.calculator = calculator;
    }

    public void run(){
        String input = input();
        int result = calculate(input);
        output(result);
    }

    private String input() {
        return inputView.inputString();
    }

    private int calculate(String input) {
        return calculator.add(input);
    }

    private void output(int result) {
        outputView.printResult(result);
    }



}
