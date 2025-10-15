package calculator;

import java.util.Arrays;
import java.util.List;

public class Calculator {
    private final List<Operand> operands;

    public Calculator(List<Operand> operands) {
        this.operands = operands;
    }

    public Calculator(String[] operandString) {
        List<Operand> operands = Arrays.stream(operandString).map(Operand::new).toList();
        this.operands = operands;
    }

    public Operand addAll() {
        Operand operand = new Operand();
        for (Operand op : operands) {
            operand = operand.add(op);
        }
        return operand;
    }

}
