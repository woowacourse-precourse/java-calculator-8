package calculator.controller;

import calculator.model.CalculateResult;
import calculator.model.Numbers;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculatorController {

    public void run() {
        String inputString = InputView.inputString();

        OutputView.printString(inputString);

        Numbers numbers = new Numbers();
        List<Integer> numberList = numbers.numberStringToIntegerList(inputString);

        int result = CalculateResult.calculateResult(numberList);

        OutputView.printResult(result);
    }
}
