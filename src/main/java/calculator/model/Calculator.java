package calculator.model;

import java.util.List;

public class Calculator {

    public int add(List<Integer> numbers) {
        validateNumbers(numbers);

        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private void validateNumbers(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("숫자 목록이 null입니다.");
        }

        for (int number : numbers) {
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
        }
    }
}