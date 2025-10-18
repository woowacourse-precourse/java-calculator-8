package calculator.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calculator {
    private final List<Operand> operands = new ArrayList<>();

    public Calculator(String inputValue) {
        Separator separator = new Separator(inputValue);
        String[] operands = separator.split(inputValue);
        Arrays.stream(operands).forEach(operand -> this.operands.add(new Operand(operand)));
    }

    public int sum() {
        return operands.stream().mapToInt(Operand::getValue).sum();
    }
}
