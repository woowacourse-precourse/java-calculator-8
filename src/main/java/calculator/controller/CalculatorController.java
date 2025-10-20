package calculator.controller;

import calculator.view.AdditionInput;
import calculator.view.Output;

import java.math.BigInteger;

public class CalculatorController {

    private final AdditionInput additionInput = new AdditionInput();
    private final Output output = new Output();

    public void run() {
        String expression = additionInput.readExpression();

        try {
            /// 사용자 입력값 확인
            output.printDemo(expression);
//            output.printResult(BigInteger.valueOf(0));
        } catch (IllegalArgumentException e) {
            output.printError(e.getMessage());
        }
    }
}
