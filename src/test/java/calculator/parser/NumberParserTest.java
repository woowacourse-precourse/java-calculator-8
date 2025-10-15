package calculator.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumberParserTest {

    private NumberParser parser;

    @BeforeEach
    void setUp() {
        parser = new NumberParser();
    }

    @Test
    void 정상_양수_파싱() {
        assertThat(parser.parse("1")).isEqualTo(1);
        assertThat(parser.parse("10")).isEqualTo(10);
        assertThat(parser.parse("999")).isEqualTo(999);
    }

    @Test
    void 큰_양수_파싱() {
        assertThat(parser.parse("1000")).isEqualTo(1000);
        assertThat(parser.parse("2147483647")).isEqualTo(2147483647);
    }

    @Test
    void leading_zeros가_있는_숫자() {
        assertThat(parser.parse("01")).isEqualTo(1);
        assertThat(parser.parse("001")).isEqualTo(1);
        assertThat(parser.parse("0123")).isEqualTo(123);
    }

    @Test
    void 음수_입력_예외() {
        assertThatThrownBy(() -> parser.parse("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수");
    }

    @Test
    void 영_입력_예외() {
        assertThatThrownBy(() -> parser.parse("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0");
    }

    @Test
    void 숫자가_아닌_문자_예외() {
        assertThatThrownBy(() -> parser.parse("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }

    @Test
    void 숫자와_문자_혼합_예외() {
        assertThatThrownBy(() -> parser.parse("1a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }

    @Test
    void 빈_문자열_예외() {
        assertThatThrownBy(() -> parser.parse(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }

    @Test
    void 소수점_숫자_예외() {
        assertThatThrownBy(() -> parser.parse("1.5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }

    @Test
    void Integer_범위_초과_예외() {
        assertThatThrownBy(() -> parser.parse("99999999999"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }

    @Test
    void 특수문자_예외() {
        assertThatThrownBy(() -> parser.parse("!"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌");
    }
}
