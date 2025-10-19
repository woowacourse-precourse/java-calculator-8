package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class InputParserTest {

    @Test
    void 커스텀_구분자를_추출한다() {
        InputParser.ParsedInput parsed = InputParser.parse("//;\n1;2;3");

        assertThat(parsed.hasCustomDelimiter()).isTrue();
        assertThat(parsed.customDelimiter()).isEqualTo(";");
        assertThat(parsed.numbers()).isEqualTo("1;2;3");
    }

    @Test
    void 리터럴_줄바꿈을_사용해도_커스텀_구분자를_추출한다() {
        InputParser.ParsedInput parsed = InputParser.parse("//;\\n1;2;3");

        assertThat(parsed.hasCustomDelimiter()).isTrue();
        assertThat(parsed.customDelimiter()).isEqualTo(";");
        assertThat(parsed.numbers()).isEqualTo("1;2;3");
    }

    @Test
    void 커스텀_구분자가_없으면_원본_문자열을_그대로_유지한다() {
        InputParser.ParsedInput parsed = InputParser.parse("1,2,3");

        assertThat(parsed.hasCustomDelimiter()).isFalse();
        assertThat(parsed.customDelimiter()).isNull();
        assertThat(parsed.numbers()).isEqualTo("1,2,3");
    }

    @Test
    void 길이가_2이상이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputParser.parse("//;;\n1;2;3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
