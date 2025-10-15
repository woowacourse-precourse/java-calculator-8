package calculator.domain;

import java.util.List;

public class Calculator {
    //숫자 더하기
    public int add(List<Integer> numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
