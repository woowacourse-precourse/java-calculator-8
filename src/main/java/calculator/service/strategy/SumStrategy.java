package calculator.service.strategy;

import java.util.List;

public class SumStrategy implements PlusStrategy {

    @Override
    public int apply(List<Integer> plus) {
        return plus.stream()
                .reduce(0, (a, b) -> a + b);
    }
}
