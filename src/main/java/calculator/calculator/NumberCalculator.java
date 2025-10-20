package calculator.calculator;

import java.util.Arrays;

public class NumberCalculator {

    public int sum(int[] numbers) {
        for (int num : numbers) {  //숫자 입력값 중 음수가 있으면 에러 반환
            if (num < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + num);
            }
        }
        return Arrays.stream(numbers).sum();
    }
}
