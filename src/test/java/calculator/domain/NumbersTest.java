package calculator.domain;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumbersTest {

    @Test
    void 숫자_리스트_합계_계산() {
        Numbers numbers = Numbers.from(List.of("1", "2", "3"));
        assertThat(numbers.calculate()).isEqualTo(6);
    }

    @Test
    void 음수가_포함되면_예외_발생() {
        assertThatThrownBy(() -> Numbers.from(List.of("1", "-2", "3")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다.");
    }

    @Test
    void 빈_입력은_0으로_처리된다() {
        Numbers numbers = Numbers.from(List.of());
        assertThat(numbers.calculate()).isEqualTo(0);
    }

}
