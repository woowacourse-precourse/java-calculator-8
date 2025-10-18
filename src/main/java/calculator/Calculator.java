package calculator;

import java.util.List;

public class Calculator {

    int calculate(List<Integer> numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}
