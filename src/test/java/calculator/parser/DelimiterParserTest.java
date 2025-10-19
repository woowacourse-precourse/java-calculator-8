package calculator.parser;

import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;

class DelimiterParserTest {

    @Test
    void 기본_구분자는_쉼표와_콜론이다() {
        String input = "1,2:3";
        Set<String> delimiters = DelimiterParser.extractDelimiters(input);

        assertThat(delimiters)
                .containsExactly(",", ":");
    }

    @Test
    void 한_글자_커스텀_구분자를_추가한다() {
        String input = "//;\\n1;2;3:2";
        Set<String> delimiters = DelimiterParser.extractDelimiters(input);

        assertThat(delimiters)
                .containsExactly(",", ":", ";");
    }

    @Test
    void 두_글자_이상의_커스텀_구분자도_허용한다() {
        String input = "//--\\n1--2--3:4";
        Set<String> delimiters = DelimiterParser.extractDelimiters(input);

        assertThat(delimiters)
                .containsExactly(",", ":", "--");
    }

    @Test
    void 커스텀_구분자_선언부를_제거하고_본문만_반환한다() {
        String input = "//;\\n1;2;3:2";
        String content = DelimiterParser.removeDelimiterSection(input);

        assertThat(content).isEqualTo("1;2;3:2");
    }

    @Test
    void 커스텀_구분자_형식이_잘못되면_예외가_발생한다() {
        String input = "//\\n1;2;3";

        assertThatThrownBy(() -> DelimiterParser.extractDelimiters(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 형식이 올바르지 않습니다");
    }

    @Test
    void 파이프_문자를_커스텀_구분자로_사용할_수_있다() {
        String input = "//|\\n1|2|3";
        Set<String> delimiters = DelimiterParser.extractDelimiters(input);

        assertThat(delimiters)
                .containsExactly(",", ":", "|");
    }

    @Test
    void 커스텀_구분자_뒤에_빈_문자열이면_본문이_빈_문자열이다() {
        String input = "//;\\n";
        String content = DelimiterParser.removeDelimiterSection(input);

        assertThat(content).isEmpty();
    }
}
