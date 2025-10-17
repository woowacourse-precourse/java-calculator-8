package calculator.domain.calculate;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("숫자 리스트를 '덧셈'하는 책임을 가진다.")
class AdderTest {

    private final Adder adder = new Adder();

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {

        @Test
        @DisplayName("정상적인 숫자 리스트가 들어올 때, 덧셈값을 반환한다.")
        void 정상_숫자리스트() {
            // given
            List<Integer> numbers = List.of(1, 2, 3);

            // when
            int result = adder.calculate(numbers);

            // then
            assertThat(result).isEqualTo(6);
        }
    }

    @Nested
    @DisplayName("예외 케이스 테스트")
    class EdgeCassTests {

        @Test
        @DisplayName("빈 숫자 리스트가 들어올 때, 0을 반환한다.")
        void 빈_숫자리스트() {
            // given
            List<Integer> numbers = List.of();

            // when
            int result = adder.calculate(numbers);

            // then
            assertThat(result).isEqualTo(0);
        }

        @Test
        @DisplayName("음수가 포함된 숫자 리스트가 들어올 때, 예외가 발생한다.")
        void 음수_포함_숫자리스트() {
            // given
            List<Integer> numbers = List.of(1, 2, -3);

            // when & then
            assertThatThrownBy(() -> adder.calculate(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("");
        }

    }
}