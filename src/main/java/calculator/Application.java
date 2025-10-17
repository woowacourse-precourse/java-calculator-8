package calculator;

import calculator.model.Calculator;
import calculator.model.Operands;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        final String operands = inputView.inputOperands();
        final Operands operand =  new Operands(operands);

        final Calculator calculator = new Calculator(operand);

        outputView.outputCalculationResult(calculator.getResult());
    }
}
