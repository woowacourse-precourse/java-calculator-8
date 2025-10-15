package calculator.controller;

import calculator.model.InputProcessor;
import calculator.model.NumberCalculator;
import calculator.model.NumberList;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalculatorController {

    public void run() {
        String inputString = InputView.inputString();

        OutputView.printString(inputString);

        InputProcessor inputProcessor = new InputProcessor();
        NumberList parsedInput = inputProcessor.numberStringToIntegerList(inputString);

        int result = NumberCalculator.calculateResult(parsedInput);

        OutputView.printResult(result);
    }
}
