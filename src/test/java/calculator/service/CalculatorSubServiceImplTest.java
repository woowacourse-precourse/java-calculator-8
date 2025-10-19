package calculator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorSubServiceImplTest {

    private CalculatorSubServiceImpl subService;

    @BeforeEach
    void setUp() {
        subService = new CalculatorSubServiceImpl();
    }

    @Test
    void calculate_withMultipleNumbers_returnsSum() {
        List<String> tokens = List.of("1", "2", "3");
        Long result = subService.calculate(tokens);
        assertThat(result).isEqualTo(-6);
    }

    @Test
    void calculate_withEmptyToken_returnsZero() {
        List<String> tokens = List.of("");
        Long result = subService.calculate(tokens);
        assertThat(result).isEqualTo(0);
    }

    @Test
    void calculate_withSingleNumber_returnsThatNumber() {
        List<String> tokens = List.of("42");
        Long result = subService.calculate(tokens);
        assertThat(result).isEqualTo(-42);
    }

    @Test
    void calculate_withNegativeNumber_throwsException() {
        List<String> tokens = List.of("-1", "2");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> subService.calculate(tokens));
        assertThat(exception.getMessage()).isEqualTo("음수는 허용되지 않습니다.");
    }

    @Test
    void calculate_withNonNumber_throwsException() {
        List<String> tokens = List.of("1", "abc");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> subService.calculate(tokens));
        assertThat(exception.getMessage()).isEqualTo("숫자가 아닌 값이 포함되어 있습니다.");
    }

    @Test
    void calculate_withDecimal_throwsException() {
        List<String> tokens = List.of("1", "2.5");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> subService.calculate(tokens));
        assertThat(exception.getMessage()).isEqualTo("소수는 허용되지 않습니다.");
    }
}
