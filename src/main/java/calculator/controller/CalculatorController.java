package calculator.controller;

import calculator.InputParser;
import calculator.model.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculatorController {

    Calculator calculator = new Calculator();

    InputView inputView = new InputView();
    OutputView outputView = new OutputView();

    public void run() {

        String userInput = inputView.readInput();

        List<Integer> numbers = InputParser.parseNumbers(userInput);

        int result = calculator.add(numbers);

        outputView.printResult(result);
    }
}
