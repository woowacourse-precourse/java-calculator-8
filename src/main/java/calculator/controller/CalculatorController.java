package calculator.controller;


import calculator.service.Seperator;
import calculator.service.SumCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;
    private final SumCalculator sumCalculator;

    public CalculatorController() {
        inputView = new InputView();
        outputView = new OutputView();
        sumCalculator = new SumCalculator();
    }

    public void startCalculator() {
        outputView.printStartMessage();
        
        Seperator seperator = new Seperator(inputView.getString());

        int result = sumCalculator.getResult(seperator.getInputNumber());
        outputView.printResult(result);
    }
}
