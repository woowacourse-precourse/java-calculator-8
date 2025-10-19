package calculator.validator;

import static java.lang.Integer.parseInt;

public class NumberValidator {

    public int toInteger(String token) {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("인식된 숫자가 없습니다");
        }

        int value = parseInt(token);
        if (value <0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + token);
        }

        return value;
    }
}
