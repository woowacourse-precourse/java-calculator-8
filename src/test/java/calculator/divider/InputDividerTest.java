package calculator.divider;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.Delimiters;
import java.util.List;
import org.junit.jupiter.api.Test;

class InputDividerTest {

    @Test
    void 숫자가_아닌_값이_입력될_경우_예외가_발생한다() {
        // given
        Delimiters delimiters = new Delimiters();
        String origin = "1,2,i";

        // when, then
        assertThatThrownBy(() -> InputDivider.separateByParsers(delimiters, origin))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력값 입니다.");
    }

    @Test
    void 음수가_입력될_경우_예외가_발생한다() {
        // given
        Delimiters delimiters = new Delimiters();
        String origin = "-1,2";

        // when, then
        assertThatThrownBy(() -> InputDivider.separateByParsers(delimiters, origin))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("음수가 입력될 수 없습니다.");
    }

    @Test
    void 정상_입력일_경우_정상작동을_확인한다() {
        // given
        Delimiters delimiters = new Delimiters();
        String origin = "1,2:3";

        // when
        List<Integer> result = InputDivider.separateByParsers(delimiters, origin);

        // then
        assertThat(result).isEqualTo(List.of(1, 2, 3));
    }

    @Test
    void 소수가_입력되었을_경우_예외가_발생한다() {
        // given
        Delimiters delimiters = new Delimiters();
        String origin = "1,2.5:3";

        // when, then
        assertThatThrownBy(() -> InputDivider.separateByParsers(delimiters, origin))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력값 입니다.");
    }
}
