package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class NumbersTest {

    @Test
    void 숫자의_합을_계산한다() {
        // given
        Numbers numbers = new Numbers();
        List<BigDecimal> value = List.of(new BigDecimal(1), new BigDecimal(2), new BigDecimal(3), new BigDecimal(4));
        numbers.addAll(value);

        // when
        BigDecimal sum = numbers.getSum();

        // then
        assertThat(sum).isEqualTo("10");
    }

    @Test
    void 실수가_있을때_합을_계산한다() {
        // given
        Numbers numbers = new Numbers();
        List<BigDecimal> value = List.of(new BigDecimal("1.1"), new BigDecimal("2"), new BigDecimal("3"));
        numbers.addAll(value);

        // when
        BigDecimal sum = numbers.getSum();

        // then
        assertThat(sum).isEqualTo("6.1");
    }
}
