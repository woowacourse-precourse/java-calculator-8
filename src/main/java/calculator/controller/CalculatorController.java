package calculator.controller;

import calculator.service.CalculatorService;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculatorController {
    private final OutputView outputView = new OutputView();
    private final InputView inputView = new InputView();
    private final CalculatorService calculatorService = new CalculatorService();

    public void run() {
        outputView.outputProblem();
        String line = inputView.inputString();

        List<Integer> numbers = calculatorService.splitDelimiter(line);
        int result = calculatorService.calculateSum(numbers);

        outputView.outputResult(result);

    }
}
