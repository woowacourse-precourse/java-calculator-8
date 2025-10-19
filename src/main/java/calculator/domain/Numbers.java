package calculator.domain;

import java.util.List;
import java.util.ArrayList;

public class Numbers {
    private final List<Integer> values;

    private Numbers(List<Integer> numbers) {
        this.values = numbers;
    }

    public static Numbers from(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int n = parseIntStrict(token);
            numbers.add(n);
        }
        Numbers num = new Numbers(numbers);
        num.validateNoNegative();
        return num;
    }

    //문자열 정수 변환
    private static int parseIntStrict(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }

    }

    // 음수가없는지 검증
    private void validateNoNegative() {
        for (Integer value : values) {
            if (value < 0) {
                throw new IllegalArgumentException();
            }
        }
    }

    public int sum() {
        int sum = 0;
        for (Integer value : values) {
            sum += value;
        }
        return sum;
    }
}
