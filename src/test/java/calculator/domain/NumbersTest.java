package calculator.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NumbersTest {
    @Test
    void 숫자의_합계_반환() {
        Numbers numbers = new Numbers(List.of(1.0, 2.0, 3.0));
        double sum = numbers.sum();
        assertThat(sum).isEqualTo(6);
    }

    @Test
    void 음수_입력_예외처리() {
        assertThatThrownBy(() -> new Numbers(List.of(-1.0, 2.0, 3.0)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수 금지");
    }
}