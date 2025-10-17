package calculator;

import java.util.List;

public class SumCalculator {
    public int sum(List<Integer> numbers) {
        int result = 0;
        for (int number : numbers) {
            result += number;
        }
        return result;
    }
}
