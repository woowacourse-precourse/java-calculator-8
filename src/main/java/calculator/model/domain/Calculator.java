package calculator.model.domain;

import java.util.List;

public class Calculator {

    public int sum(List<String> numbers) {
        validateNumbers(numbers);
        return numbers.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private void validateNumbers(List<String> numbers) {
        for (String number : numbers) {
            int num;
            try {
                num = Integer.parseInt(number);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 형식의 숫자가 포함되어 있습니다.");
            }
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
        }
    }
}
