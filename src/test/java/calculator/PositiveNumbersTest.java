package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PositiveNumbersTest {
    @DisplayName("리스트에 포함된 숫자들의 합 계산")
    @Test
    void sumAllNumbers() {
        List<PositiveNumber> numberList = List.of(
                new PositiveNumber("1"),
                new PositiveNumber("2"),
                new PositiveNumber("3")
        );
        PositiveNumbers positiveNumbers = new PositiveNumbers(numberList);
        int sum = positiveNumbers.sum();
        assertThat(sum).isEqualTo(6);
    }
}
