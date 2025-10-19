package calculator.application.service;

import calculator.application.port.inbound.CalculateUseCase;

import java.util.List;

public class CalculatorService implements CalculateUseCase {
    @Override
    public long sum(List<Long> data) {
        return data.stream()
                .mapToLong(x -> x)
                .sum();
    }
}
