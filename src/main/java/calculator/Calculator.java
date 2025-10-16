package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;

public class Calculator {
    private final Validator validator;
    private final InputView inputView;
    private final OutputView outputView;

    public Calculator(Validator validator, InputView inputView, OutputView outputView) {
        this.validator = validator;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        outputView.printRequestMessage();
        String input = inputView.readInput();
        if (validator.validateInputIsEmpty(input)) {
            outputView.printResult(0);
            return;
        }
        //* 구분자 구현 *//
    }
}
