package calculator.domain;

import java.util.ArrayList;

public class Calculator {
    private int sum = 0;

    public int sum(ArrayList<String> operands) {
        for (String operand : operands) {
            if (operand.contains("-")) {
                throw new IllegalArgumentException("음수를 입력할 수 없습니다.");
            } else {
                sum += Integer.parseInt(operand);
            }
        }

        return sum;
    }
}
