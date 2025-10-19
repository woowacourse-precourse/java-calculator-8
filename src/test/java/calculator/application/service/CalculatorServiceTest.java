package calculator.application.service;

import calculator.application.port.inbound.CalculateUseCase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CalculatorServiceTest {
    @Test
    @DisplayName("빈 값일 경우 0 반환")
    void emptyValueIsZero() {
        // give
        CalculateUseCase calculateUseCase = new CalculatorService();
        List<Long> data = List.of();

        // when
        long sum = calculateUseCase.sum(data);

        // then
        assertThat(sum).isEqualTo(0);


    }

}