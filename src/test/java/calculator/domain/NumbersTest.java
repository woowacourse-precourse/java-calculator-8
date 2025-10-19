package calculator.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumbersTest {
    @Test
    void 쉼표_기본_구분자_테스트() {
        Numbers numbers = Numbers.from("1,2,3");
        assertThat(numbers.calculate()).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_테스트() {
        Numbers numbers = Numbers.from("//;\\n1;2;3");
        assertThat(numbers.calculate()).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_형식이_잘못_되었을_경우() {
        assertThatThrownBy(() -> Numbers.from("/;\\n1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 형식이 잘못되었습니다.");
    }

    @Test
    void 음수가_포함된_경우_예외() {
        assertThatThrownBy(() -> Numbers.from("1,-2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다.");
    }

}