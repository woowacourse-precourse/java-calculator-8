package calculator.service;

import java.util.List;

public class CalculatorService {

    public Long calculate(List<Long> numbers) {
        Long total = 0L;

        for (Long number : numbers) {
            if (isOverflow(total, number)) {
                throw new IllegalArgumentException("가능 계산 결과 범위를 초과했습니다.");
            }
            total += number;
        }

        return total;
    }

    private boolean isOverflow(Long a, Long b) {
        return a > 0 && b > 0 && a > Long.MAX_VALUE - b;
    }
}
