package calculator.controller;

import calculator.service.Adder;
import calculator.service.Parser;
import calculator.service.Spliter;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class CalculatorController {
    private Spliter spliter;
    private Parser parser;
    private Adder adder;
    private InputView inputView;
    private OutputView outputView;

    public CalculatorController() {
        spliter = new Spliter();
        parser = new Parser();
        adder = new Adder();
        inputView = new InputView();
        outputView = new OutputView();
    }

    public void run() {
        String userInput = inputView.getUserInput();
        List<String> rawNumbers = spliter.splitUserInput(userInput);
        List<Long> numbers = parser.getParsedNumbers(rawNumbers);
        Long result = adder.addNumbers(numbers);
        outputView.printResult(result);
    }
}
