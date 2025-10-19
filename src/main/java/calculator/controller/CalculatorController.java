package calculator.controller;

import calculator.model.StringCalculator;
import calculator.view.InOutView;

public class CalculatorController {
    private final StringCalculator stringCalculator;
    private final InOutView inOutView;

    public CalculatorController(StringCalculator stringCalculator, InOutView inOutView){
        this.stringCalculator = stringCalculator;
        this.inOutView = inOutView;
    }

    public void process(){
        String input = inOutView.input();
        inOutView.output(stringCalculator.calculate(input));
    }
}
