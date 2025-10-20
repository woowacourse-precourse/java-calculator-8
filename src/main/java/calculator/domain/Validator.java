package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Validator {
    private final List<String> input;

    public Validator(List<String> input) {
        this.input = input;
    }

    public List<String> validateValue() {
        // 입력이 비어있는 경우
        if (input.isEmpty()) {
            return new ArrayList<>();
        }

        for (int i = 0; i < input.size(); i++) {
            String s = input.get(i);

            // String이 비어있는 경우
            if (s.isBlank()) {
                throw new IllegalArgumentException();
            }

            // String이 숫자가 아닐 경우
            if (!s.matches("\\d+")) {
                throw new IllegalArgumentException();
            }

            // 음수 검사
            int num = Integer.parseInt(s);
            if (num < 0) {
                throw new IllegalArgumentException();
            }
        }

        return input;
    }
}
