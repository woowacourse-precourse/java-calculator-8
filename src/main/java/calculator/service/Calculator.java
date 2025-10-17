package calculator.service;

import java.util.List;

public class Calculator {

    public int sum(List<Integer> numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}
