package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class PositiveNumbersTest {

    @Test
    void 양수_목록_객체_생성() {
        // given
        final List<String> input = List.of("1", "2", "3");

        // when
        final PositiveNumbers numbers = new PositiveNumbers(input);

        // then
        assertThat(numbers.getValue()).hasSize(3);
        assertThat(numbers.getValue().getFirst()).isEqualTo(new PositiveNumber("1"));
        assertThat(numbers.getValue().getLast()).isEqualTo(new PositiveNumber("3"));
    }

    @Test
    void 양수_목록_객체_더하기() {
        // given
        final List<String> input = List.of("1", "2", "3");

        // when
        final PositiveNumbers numbers = new PositiveNumbers(input);

        // then
        assertThat(numbers.sum()).isEqualTo(6);
    }
}