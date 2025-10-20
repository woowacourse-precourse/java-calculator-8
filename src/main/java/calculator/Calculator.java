package calculator;

import java.util.List;

public class Calculator {

    public int sum(List<Integer> numbers) {
        int sum = 0;
        for (int number : numbers) {
            validatePositive(number);
            sum += number;
        }
        return sum;
    }

    private void validatePositive(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
    }
}
