package calculator.controller;

import calculator.model.Calculator;
import calculator.model.Extractor;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class Controller {
    private static InputView inputView = new InputView();
    private static Extractor extractor = new Extractor();
    private static Calculator calculator = new Calculator();
    private static OutputView outputView = new OutputView();

    public void run() {
        String expression = inputView.inputExpression();
        List<Integer> numbers = extractor.extractNumbers(expression);
        int result = calculator.add(numbers);
        outputView.outputResult(result);
    }
}
