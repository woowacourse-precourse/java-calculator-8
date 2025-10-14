package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class NumbersTest {

    @Test
    void 숫자의_합을_계산한다() {
        // given
        Numbers numbers = new Numbers();
        List<Integer> value = List.of(1, 2, 3, 4);
        numbers.addAll(value);

        // when
        Integer sum = numbers.getSum();

        // then
        assertThat(sum).isEqualTo(10);
    }
}
