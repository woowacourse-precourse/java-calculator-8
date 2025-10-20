package calculator;

import java.util.List;

public class StringCalculator {

    private final InputParser parser = new InputParser();

    public int add(String input) {
        if (input == null) {
            throw new IllegalArgumentException("입력이 null 입니다.");
        }
        if (input.isEmpty()) {
            return 0;
        }

        List<String> tokens = parser.parseTokens(input);
        int sum = 0;

        for (String token : tokens) {
            validate(token);
            int n = Integer.parseInt(token);
            if (n < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + n);
            }
            sum += n;
        }
        return sum;
    }

    private void validate(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("빈 값은 허용되지 않습니다.");
        }
        if (token.trim().length() != token.length()) {
            throw new IllegalArgumentException("공백이 포함된 값은 허용되지 않습니다: '" + token + "'");
        }
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("입력값이 숫자가 아닙니다: " + token);
            }
        }
    }
}
