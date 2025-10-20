package calculator;

import java.util.List;

public class Calculator {
    public int total(List<Integer> numbers) {
        int result = 0;
        for (int n : numbers) {
            try {
                result = Math.addExact(result, n);
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("계산 결과가 정수(int) 표현 범위를 초과합니다. 더 작은 값을 입력 해 주세요");
            }
        }
        return result;
    }
}
