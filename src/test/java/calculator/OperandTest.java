package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OperandTest {
    private static final String BIG_VALUE = "1" + "0".repeat(100);

    @Test
    void 입력이_빈_문자열인_경우_0으로_취급한다() {
        String input = "";
        Operand operand = new Operand(input);
        Operand target = new Operand("0");

        assertThat(operand).isEqualTo(target);
    }

    @Test
    void 문자가_포함된_경우_예외가_발생해야_한다() {
        String input = "a12";
        assertThatThrownBy(() -> new Operand(input)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 큰_값이_입력되어도_오버플로우가_발생하지_않는다() {
        assertThatNoException().isThrownBy(() -> new Operand(BIG_VALUE));
    }

    @Test
    void add_오버플로우가_발생하지_않는다() {
        Operand operand = new Operand(BIG_VALUE);
        operand = operand.add(operand);
        assertThat(operand).isEqualTo(new Operand("2" + "0".repeat(100)));
    }
}