package calculator;

import java.util.List;

public class Calculator {

    public static int add(List<Integer> numbers) {

        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        
        int sum = 0;
        for (int number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            sum += number;
        }

        return sum;
    }
}
