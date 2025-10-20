package calculator;

import java.util.List;

public class Calculator {
    public int calculate (String input) {
        if (input.isBlank())
            return 0;

        List<Integer> operands = OperandExtractor.extractOperand(input);

        return operands.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}
