package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class OperandTest {
    private static final String MAX_VALUE = String.valueOf(Long.MAX_VALUE);
    private static final String OUT_OF_RANGE_VALUE = "9223372036854775808";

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
    void 범위를_초과하는_값이_입력되면_예외가_발생해야_한다() {
        assertThatThrownBy(() -> new Operand(OUT_OF_RANGE_VALUE)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void add_덧셈_결과_오버플로우_발생시_예외가_발생해야_한다() {
        Operand operand = new Operand(MAX_VALUE);
        Operand target = new Operand("1");

        assertThatThrownBy(() -> operand.add(target)).isInstanceOf(IllegalArgumentException.class);

    }
}