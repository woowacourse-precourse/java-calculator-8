package calculator.controller;

import java.io.IOException;
import java.util.List;

import calculator.model.Calculator;
import calculator.model.Separator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class CalcController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    private final Calculator calculator = new Calculator();
    private final Separator separator = new Separator();

    public void execute() throws IOException {
        String input = inputView.readInput();
        List<Integer> numbers = separator.separate(input);
        int result = calculator.add(numbers);
        outputView.printResult(result);
    }
}
