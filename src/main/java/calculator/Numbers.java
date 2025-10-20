package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    private final List<Integer> values;

    public Numbers(String[] stringNumbers) {
        List<Integer> numbers = parseNumber(stringNumbers);
        validate(numbers);
        this.values = numbers;
    }

    private List<Integer> parseNumber(String[] stringNumbers) {
        List<Integer> numbers = new ArrayList<>();
        for (String s : stringNumbers) {
            int number = Integer.parseInt(s);
            numbers.add(number);
        }

        return numbers;
    }

    private void validate(List<Integer> numbers) {
        for (int i : numbers) {
            if (i < 0) {
                throw new IllegalArgumentException("양수만 입력해야 합니다.");
            }
        }
    }

    public int sum() {
        int total = 0;
        for (int i : values) {
            total += i;
        }
        return total;
    }
}
