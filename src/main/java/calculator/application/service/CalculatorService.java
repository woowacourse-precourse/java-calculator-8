package calculator.application.service;

import calculator.application.port.inbound.CalculateUseCase;

import java.util.List;

public class CalculatorService implements CalculateUseCase {
    @Override
    public int sum(List<Integer> data) {
        return data.stream()
                .mapToInt(x -> x)
                .sum();
    }
}
