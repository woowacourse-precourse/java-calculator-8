package calculator;

import calculator.model.Calculator;
import calculator.model.Operands;
import calculator.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();

        final String operands = inputView.inputOperands();

        final Operands operand =  new Operands(operands);

        final Calculator calculator = new Calculator(operand);
    }
}
