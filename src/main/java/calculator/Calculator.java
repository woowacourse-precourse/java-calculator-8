package calculator;

import java.util.ArrayList;

public class Calculator {

    private final Viewer viewer;
    private final Operator operator;
    private final OperandProcessor operandProcessor;

    public Calculator() {
        this.viewer = new Viewer();
        this.operator = new Operator();
        this.operandProcessor = new OperandProcessor();
    }

    public void on() {
        String userInput = viewer.getUserInput();
        ArrayList<Integer> operands = operandProcessor.parseOperands(userInput);
        int result = operator.execute(operands);
        viewer.printResult(result);
    }

}
