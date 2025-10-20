package calculator.model;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CalculatorTest {
    @Test
    public void 값들이_알맞게_더해지는_지() {
        //Given
        SoftAssertions softly = new SoftAssertions();
        Calculator calculator = new Calculator();

        List<Integer> numbers1 = List.of(1, 2, 3, 4);
        List<Integer> numbers2 = List.of(2, 2, 4, 3, 5);
        List<Integer> numbers3 = List.of(2, 3, 1);

        //When
        int sum1 = calculator.add(numbers1);
        int sum2 = calculator.add(numbers2);
        int sum3 = calculator.add(numbers3);

        //Then
        softly.assertThat(sum1).isEqualTo(10);
        softly.assertThat(sum2).isEqualTo(16);
        softly.assertThat(sum2).isEqualTo(6);
    }
}
