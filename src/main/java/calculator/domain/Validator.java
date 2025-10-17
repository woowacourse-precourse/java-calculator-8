package calculator.domain;

public class Validator {
    private final String[] input;

    public Validator(String[] input) {
        this.input = input;
    }

    public String[] validateValue() {
        // 입력이 비어있는 경우
        if (input.length == 0) {
            return new String[0];
        }

        for (int i = 0; i < input.length; i++) {
            String s = input[i];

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
