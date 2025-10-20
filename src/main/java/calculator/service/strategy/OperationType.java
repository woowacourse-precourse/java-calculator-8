package calculator.service.strategy;

import java.util.List;

public enum OperationType implements PlusStrategy {
    PLUS("+") {
        public int apply(List<Integer> plus) {
            return plus.stream()
                    .reduce(0, Integer::sum);
        }
    };
    private final String symbol;

    OperationType(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
