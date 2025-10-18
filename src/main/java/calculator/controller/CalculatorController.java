package calculator.controller;

import calculator.domain.Calculator;
import calculator.view.InputVeiw;
import calculator.view.OutputView;

public class CalculatorController {
    private final InputVeiw inputVeiw = new InputVeiw();
    private final OutputView outputVeiw = new OutputView();
    private final Calculator calculator = new Calculator();

    public void run() {
        String expression = inputVeiw.inputExpression();
        int result = calculator.add(expression);

        outputVeiw.outputResult(result);
    }
}
