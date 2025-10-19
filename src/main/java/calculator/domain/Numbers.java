package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Numbers {

    private final List<Integer> numbers;

    public Numbers(String[] stringNumbers) {
        List<Integer> parsedNumbers = new ArrayList<>();
        for (String s : stringNumbers) {

            if (s.isEmpty()) {
                continue;
            }

            int number = parseToInt(s);
            validateNegative(number);
            parsedNumbers.add(number);
        }
        this.numbers = parsedNumbers;
    }

    public int sum() {
        int result = 0;
        for (int number : this.numbers) {
            result += number;
        }
        return result;
    }

    private int parseToInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력값 중에 숫자가 아닌 값이 있습니다.");
        }
    }

    private void validateNegative(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("입력값 중에 음수가 있습니다.");
        }
    }

}
