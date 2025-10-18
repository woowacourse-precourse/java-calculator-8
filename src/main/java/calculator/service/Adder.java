package calculator.service;

import java.util.List;

public class Adder {
    /**
     * 숫자 리스트의 모든 숫자의 합을 반환하는 메서드
     *
     * @param numbers
     * @return sum
     */
    public Long addNumbers(List<Long> numbers) {
        Long sum = 0L;
        for (Long number : numbers) {
            sum += number;
        }
        return sum;
    }
}
