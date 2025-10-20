package calculator.operator;

import java.util.List;

public class SumOperator {
    public int sum(List<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
