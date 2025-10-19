package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputParserTest {

    private InputParser parser;

    @BeforeEach
    void setUp() {
        NumberValidator validator = new NumberValidator();
        parser = new InputParser(validator);
    }

    @Test
    @DisplayName("빈 문자열은 빈 리스트를 반환한다")
    void 빈_문자열은_빈_리스트를_반환한다() {
        List<Integer> result = parser.parse("");
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("null은 빈 리스트를 반환한다")
    void null은_빈_리스트를_반환한다() {
        List<Integer> result = parser.parse(null);
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("쉼표 구분자로 숫자를 분리한다")
    void 쉼표_구분자로_숫자를_분리한다() {
        List<Integer> result = parser.parse("1,2,3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("콜론 구분자로 숫자를 분리한다")
    void 콜론_구분자로_숫자를_분리한다() {
        List<Integer> result = parser.parse("1:2:3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("쉼표와 콜론을 함께 사용할 수 있다")
    void 쉼표와_콜론을_함께_사용할_수_있다() {
        List<Integer> result = parser.parse("1,2:3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("커스텀 구분자로 숫자를 분리한다")
    void 커스텀_구분자로_숫자를_분리한다() {
        List<Integer> result = parser.parse("//;\\n1;2;3");
        assertThat(result).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("숫자가 아닌 값이 포함되면 예외를 발생시킨다")
    void 숫자가_아닌_값이_포함되면_예외를_발생시킨다() {
        assertThatThrownBy(() -> parser.parse("1,a,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌 값이 포함되어 있습니다");
    }

    @Test
    @DisplayName("음수가 포함되면 예외를 발생시킨다")
    void 음수가_포함되면_예외를_발생시킨다() {
        assertThatThrownBy(() -> parser.parse("1,-2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }
}
