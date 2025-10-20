package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @DisplayName("리스트에 포함된 숫자들의 합 계산")
    @Test
    void sumAllNumbers() {
        List<PositiveNumber> numberList = List.of(
                new PositiveNumber("1"),
                new PositiveNumber("2"),
                new PositiveNumber("3")
        );
        Calculator calculator = new Calculator(numberList);
        int sum = calculator.calculateSum();
        assertThat(sum).isEqualTo(6);
    }
}
