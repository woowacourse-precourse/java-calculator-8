package calculator;

import java.util.List;

public class Calculator {
    private static final Calculator INSTANCE = new Calculator();

    public int calculate(List<Integer> values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    public static Calculator getInstance() {
        return INSTANCE;
    }

    private Calculator() {

    }
}
