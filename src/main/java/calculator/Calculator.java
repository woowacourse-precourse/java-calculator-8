package calculator;

import calculator.model.Numbers;
import calculator.util.StringParser;

public class Calculator {

    public int add(String input) {
        // 입력 유효성 검증
        if (input == null || input.isEmpty()) {
            return 0;
        }

        StringParser parser = new StringParser();
        Numbers numbers = parser.parse(input);

        // 결과 반환
        return numbers.sum();
    }
}