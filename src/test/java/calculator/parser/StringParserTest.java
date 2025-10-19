package calculator.parser;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class StringParserTest {

    @Test
    void 기본_구분자_성공적으로_파싱_되어야_한다() {
        assertThat(StringParser.parse("1:2:3")).isEqualTo(List.of(1, 2, 3));
    }

    @Test
    void 커스텀_구분자_성공적으로_파싱_되어야_한다() {
        assertThat(StringParser.parse("//?\n1:2?3")).isEqualTo(List.of(1, 2, 3));
    }

    @Test
    void 빈_문자열_입력시_0_반환해야한다() {
        assertThat(StringParser.parse("")).isEqualTo(List.of(0));
    }

    @Test
    void 음수_입력시_예외_반환() {
        assertThatThrownBy(() -> StringParser.parse("//?\n1:-2?3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 숫자가_아닌_문자_입력시_예외_반환() {
        assertThatThrownBy(() -> StringParser.parse("//?\n1:x?3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}