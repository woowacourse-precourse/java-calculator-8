package calculator.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class NumberTest {
    @Test
    void 정수가_들어왔을_떄() {
        Number number = Number.from("0");

        assertEquals(0, number.getNumber());
    }

    @Test
    void 빈값_들어왔을_떄() {
        Number number = Number.from("");

        assertEquals(0, number.getNumber());
    }

    @Test
    void 소수_포함된_경우_예외() {
        assertThatThrownBy(() -> Number.from("1.3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("정수가 아닌 값이 포함되어 있습니다.");
    }

    @Test
    void 공백_포함된_경우_예외() {
        assertThatThrownBy(() -> Number.from(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백이 포함되면 안됩니다.");
    }


    @Test
    void 음수가_포함된_경우_예외() {
        assertThatThrownBy(() -> Number.from("-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다.");
    }
}