package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculateController {
    private static final String EXCEPTION_WRONG_INPUT_MESSAGE = "잘못된 값을 입력하였습니다.";
    private static final String EXCEPTION_MINUS_NUM_MESSAGE = "음수 값이 포함되어 있습니다.";
    private static final String EXCEPTION_NOT_BLANK = "입력은 공백일 수 없습니다.";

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
