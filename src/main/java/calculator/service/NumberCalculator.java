package calculator.service;

import java.util.List;

public class NumberCalculator {

    public int sum(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
}
