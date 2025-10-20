package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Numbers {
    private final List<Integer> numbers;

    public Numbers(String [] stringNumbers) {
        this.numbers = Arrays.stream(stringNumbers)
                .filter(text -> !text.trim().isEmpty())
                .map(this::toInt)
                .collect(Collectors.toList());
    }

    private int toInt(String text) {
        int number;

        try {
            number = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다.");
        }
        // 음수인 경우 IllegalArgumentException 발생
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }

        return number;
    }

    public int sum() {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }
}