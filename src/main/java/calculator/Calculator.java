package calculator;

import java.util.List;

public class Calculator {

    // List<Integer>를 인자로 받고 int를 반환해야 합니다.
    public int sum(List<Integer> numbers) {
        int sum = 0;

        // 리스트의 모든 요소를 더합니다.
        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}