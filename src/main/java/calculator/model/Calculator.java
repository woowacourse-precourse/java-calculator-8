package calculator.model;

public class Calculator {

    private final int result;

    public Calculator(Operands operands) {
        this.result = calculateOperands(operands);
    }

    private int calculateOperands(Operands operands) {
        int calculateResult = 0;

        for(int number : operands.getOperands()) {
            calculateResult += number;
        }

        return calculateResult;
    }

    public int getResult() {
        return result;
    }
}
