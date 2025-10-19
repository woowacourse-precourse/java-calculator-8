package calculator.parser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BaseSeparatorParserTest {

    private final BaseSeparatorParser parser = new BaseSeparatorParser();

    @Test
    @DisplayName("공백을 분리하면 공백을 반환한다")
    void parse_blank() {
        // given
        String input = "";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("");
    }

    @Test
    @DisplayName("콤마(,) 구분자로 문자열을 분리한다")
    void parse_withCommaSeparator() {
        // given
        String input = "1,2,3";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("콜론(:) 구분자로 문자열을 분리한다")
    void parse_withColonSeparator() {
        // given
        String input = "4:5:6";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("4", "5", "6");
    }

    @Test
    @DisplayName("콤마와 콜론이 혼합된 경우에도 정상적으로 분리한다")
    void parse_withMixedSeparators() {
        // given
        String input = "7,8:9";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("7", "8", "9");
    }

    @Test
    @DisplayName("구분자가 없는 경우 단일 요소 리스트를 반환한다")
    void parse_singleNumber() {
        // given
        String input = "10";

        // when
        List<String> result = parser.parse(input);

        // then
        assertThat(result).containsExactly("10");
    }

}
