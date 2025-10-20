package calculator.service.strategy;

import java.util.List;

@FunctionalInterface
public interface PlusStrategy {
    int apply(List<Integer> operands);
}
