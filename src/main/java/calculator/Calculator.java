package calculator;

import java.util.List;

public class Calculator {

    public int sum(List<Integer> numbers) {
        int sum = 0;

        // 리스트의 모든 요소를 더합니다.
        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}