package calculator;

import java.util.List;

public class InputValidator {

    public void validateNumbers(List<Integer> numbers) {
        for (int num : numbers) {
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
        }
    }
}
