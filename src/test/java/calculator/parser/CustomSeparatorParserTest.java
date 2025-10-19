package calculator.parser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CustomSeparatorParserTest {

    private final CustomSeparatorParser parser = new CustomSeparatorParser();

    @Test
    @DisplayName("세미콜론(;)을 커스텀 구분자로 사용하는 경우 정상적으로 분리된다")
    void parse_withSemicolonSeparator() {
        // given
        String input = "//;\\n1;2;3";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("여러 자리 구분자(***)를 사용하는 경우 정상적으로 분리된다")
    void parse_withMultipleCharSeparator() {
        // given
        String input = "//***\\n4***5***6";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("4", "5", "6");
    }

    @Test
    @DisplayName("본문에 커스텀 구분자가 포함되지 않은 경우 단일 요소 리스트를 반환한다")
    void parse_withoutSeparatorInBody() {
        // given
        String input = "//;\\n10";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("10");
    }

}
