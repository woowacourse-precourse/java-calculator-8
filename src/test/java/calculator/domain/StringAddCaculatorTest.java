package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StringAddCaculatorTest {

    private StringAddCaculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringAddCaculator();
    }

    @Test
    void 기본_구분자_합계() {
        int result = calculator.addString("1,2:3");
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_합계() {
        int result = calculator.addString("//;\n1;2;3");
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 큰따옴표_빈문자열은_0() {
        int result = calculator.addString("\"\"");
        assertThat(result).isZero();
    }

    @Test
    void 음수_포함시_예외() {
        assertThatThrownBy(() -> calculator.addString("1,-2,3"))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
