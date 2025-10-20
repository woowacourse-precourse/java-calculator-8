package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public final class StringAddCalculator {
    private StringAddCalculator() {}

    public static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0; // 빈 문자열은 0
        }

        Delimiter delimiter = Delimiter.from(input);
        String numbers = delimiter.stripHeader(input);
        List<String> tokens = delimiter.split(numbers);

        // 커스텀 헤더 이후 숫자 라인이 비어 있으면 0
        if (numbers == null || numbers.isBlank()) {
            return 0;
        }

        Validator.validateNoEmptyToken(tokens);   // 연속 구분자 등 빈 토큰 방지
        List<Integer> ints = Validator.parseIntegers(tokens);
        Validator.validateNoNegative(ints);       // -1 등 음수 입력은 예외

        int sum = 0;
        for (int v : ints) sum += v;
        return sum;
    }
}
