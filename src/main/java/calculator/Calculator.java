package calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private final List<Operand> operands;

    public Calculator(List<Operand> operands) {
        this.operands = new ArrayList<>(operands);
    }

    public Operand addAll() {
        Operand operand = new Operand();
        for (Operand op : operands) {
            operand = operand.add(op);
        }
        return operand;
    }

}
