package calculator.parser;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DelimiterParserTest {

    @Test
    void 기본_구분자를_사용해_문자열을_분리한다() {
        String input = "1,2:3";
        String delimiters = DelimiterParser.extractDelimiters(input);
        assertThat("1,2:3".split(delimiters))
                .containsExactly("1", "2", "3");
    }

    @Test
    void 한_글자_커스텀_구분자로_문자열을_분리한다() {
        String input = "//;\n1;2;3:2";
        String delimiters = DelimiterParser.extractDelimiters(input);
        assertThat("1;2;3:2".split(delimiters))
                .containsExactly("1", "2", "3", "2");
    }

    @Test
    void 두_글자_이상의_커스텀_구분자도_허용한다() {
        String input = "//--\n1--2--3:4";
        String delimiters = DelimiterParser.extractDelimiters(input);
        assertThat("1--2--3:4".split(delimiters))
                .containsExactly("1", "2", "3", "4");
    }

    @Test
    void 커스텀_구분자_선언부를_제거하고_본문만_반환한다() {
        String input = "//;\n1;2;3:2";
        String content = DelimiterParser.removeDelimiterSection(input);
        assertThat(content).isEqualTo("1;2;3:2");
    }

    @Test
    void 커스텀_구분자_형식이_잘못되면_예외가_발생한다() {
        String input = "//\n1;2;3";
        assertThatThrownBy(() -> DelimiterParser.extractDelimiters(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 형식이 올바르지 않습니다");
    }

    @Test
    void 파이프_문자를_커스텀_구분자로_사용할_수_있다() {
        String input = "//|\n1|2|3";
        String delimiters = DelimiterParser.extractDelimiters(input);
        assertThat("1|2|3".split(delimiters))
                .containsExactly("1", "2", "3");
    }
}
