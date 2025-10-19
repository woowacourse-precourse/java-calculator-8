package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.exception.ExceptionMessage;
import calculator.exception.IllegalNumberException;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class NumbersTest {

    @Test
    void 숫자를_변환_후_정상적으로_저장한다() {
        // given
        List<String> parsedNumbers = List.of("11", "22", "3");
        Numbers numbers = new Numbers();

        // when
        numbers.setValue(parsedNumbers);
        List<BigDecimal> result = numbers.getValue();

        // then
        assertThat(result)
                .hasSize(3)
                .containsExactly(new BigDecimal(11), new BigDecimal(22), new BigDecimal(3));
    }

    @Test
    void 비어있는_문자일_경우_0으로_처리한다() {
        // given
        List<String> parsedNumber = List.of("");
        Numbers numbers = new Numbers();

        // when
        numbers.setValue(parsedNumber);
        List<BigDecimal> result = numbers.getValue();

        // then
        assertThat(result).containsExactly(BigDecimal.ZERO);
    }

    @Test
    void 숫자_변환_시_숫자가_아닌것이_포함되어_있으면_예외가_발생한다() {
        // given
        List<String> parsedNumbers = List.of("11", "22", "notNumber");
        Numbers numbers = new Numbers();

        // when, then
        assertThatThrownBy(() -> numbers.setValue(parsedNumbers))
                .isInstanceOf(IllegalNumberException.class)
                .hasMessage(ExceptionMessage.WRONG_NUMBER_INPUT.getMessage());
    }

    @Test
    void 숫자_변환_시_음수가_포함되어_있으면_예외가_발생한다() {
        // given
        List<String> parsedNumbers = List.of("11", "22", "-1");
        Numbers numbers = new Numbers();

        // when, then
        assertThatThrownBy(() -> numbers.setValue(parsedNumbers))
                .isInstanceOf(IllegalNumberException.class)
                .hasMessage(ExceptionMessage.NEGATIVE_NUMBER_NOT_ALLOWED.getMessage());
    }

    @Test
    void 숫자의_합을_계산한다() {
        // given
        Numbers numbers = new Numbers();
        List<BigDecimal> value = List.of(new BigDecimal(1), new BigDecimal(2), new BigDecimal(3), new BigDecimal(4));
        numbers.addAll(value);

        // when
        BigDecimal sum = numbers.getSum();

        // then
        assertThat(sum).isEqualTo(new BigDecimal(10));
    }

    @Test
    void 실수가_있을때_합을_계산한다() {
        // given
        Numbers numbers = new Numbers();
        List<BigDecimal> value = List.of(new BigDecimal("1.1"), new BigDecimal("2"), new BigDecimal("3"));
        numbers.addAll(value);

        // when
        BigDecimal sum = numbers.getSum();

        // then
        assertThat(sum).isEqualTo("6.1");
    }
}
