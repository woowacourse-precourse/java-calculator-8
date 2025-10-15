package calculator;

import java.util.Arrays;
import java.util.List;

public class Operands {
    private final List<Operand> operands;

    public Operands(List<Operand> operands) {
        this.operands = operands;
    }

    public Operands(String[] operandString) {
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
