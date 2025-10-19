package calculator;

import java.util.List;

public class Calculator {

    int calculate(List<Integer> tokens) {
        int sum = 0;
        for (int num : tokens) {
            if (sum > Integer.MAX_VALUE - num) {
                throw new ArithmeticException("오버플로우가 발생했습니다.");
            }
            sum += num;
        }
        return sum;
    }
}
