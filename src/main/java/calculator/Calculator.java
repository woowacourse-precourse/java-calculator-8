package calculator;

import java.util.List;

public class Calculator {

    public int addAll(List<Integer> nums) {
        int sum = 0;
        for (Integer num : nums) {
            validate(sum, num);
            sum += num;
        }
        return sum;
    }

    private void validate(int sum, int num) {
        if ((num > 0 && sum > Integer.MAX_VALUE - num) || (num < 0 && sum < Integer.MIN_VALUE - num)) {
            throw new IllegalArgumentException();
        }
    }
}
