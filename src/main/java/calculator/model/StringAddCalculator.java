package calculator.model;

import java.util.List;

public final class StringAddCalculator {
    private static final String MSG_NEGATIVE = "[입력오류] 음수 금지: 0 이상 입력";

    public int sum(List<Integer> numbers) {
        int sum = 0;
        for (int n : numbers) {
            if (n < 0) throw new IllegalArgumentException(MSG_NEGATIVE);
            sum += n;
        }
        return sum;
    }
}