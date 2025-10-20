package calculator.domain;

import java.util.List;

public class Calculator {
    //숫자 더하기
    public int add(Numbers numbers) {
        List<Integer> nums  = numbers.getValues();
        return nums.stream().mapToInt(Integer::intValue).sum();
    }
}
