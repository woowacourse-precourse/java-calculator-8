package calculator.domain;

import java.util.List;

public class Calculator {
//    추출된 숫자들을 모두 더하고 반환
    public int add(List<Integer> numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}
