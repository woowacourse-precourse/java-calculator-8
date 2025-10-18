package calculator;

import calculator.domain.StringAddCalculator;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;


public class StringAddCalculatorTest {

    final StringAddCalculator calc = new StringAddCalculator();

    @Test void F01_빈입력은0() {
        assertThat(calc.add("")).isEqualTo(0);
        assertThat(calc.add(null)).isEqualTo(0);
    }



}
