package calculator.number;

import java.util.List;

public final class SumCalculator {
    private SumCalculator() {
    }

    public static int sum(List<Integer> nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }
}
