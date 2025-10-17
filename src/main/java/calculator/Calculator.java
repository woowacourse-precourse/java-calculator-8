package calculator;

import java.util.Deque;

public class Calculator {
    public static int calculate(Deque<Integer> numStack) {
        int sum = 0;
        while (!numStack.isEmpty()) {
            int num = numStack.pop();
            if (num != InputParser.DELIMITER_MARKER) {
                sum += num;
            }
        }
        return sum;
    }

}
