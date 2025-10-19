package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculateController {
    private final InputView inputView;
    private final OutputView outputView;

    public CalculateController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start() {
        int resultNum;

        inputView.printInputInfo();
        List<Integer> numbers = inputView.parseNumbers();

        resultNum = Calculator.calculate(numbers); // ??
        outputView.printResultNum(resultNum);
    }
}
