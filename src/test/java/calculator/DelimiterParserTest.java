package calculator;

import calculator.domain.DelimiterParser;
import calculator.exception.ErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("구분자 파서 테스트")
public class DelimiterParserTest {

    private DelimiterParser delimiterParser;

    @BeforeEach
    void setUp() {
        delimiterParser = new DelimiterParser();
    }

    @Test
    @DisplayName("쉼표 구분자로 문자열을 분리한다")
    void 쉼표_구분자로_문자열을_분리한다(){
        // given
        String input = "1,2,3";

        // when
        String[] result = delimiterParser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 콜론_구분자로_문자열을_분리한다(){
        // given
        String input = "1:2:3";

        // when
        String[] result = delimiterParser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 혼합_구분자로_문자열을_분리한다(){
        // given
        String input = "1,2:3";

        // when
        String[] result = delimiterParser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자로_문자열을_분리한다(){
        // given
        String input = "//;\n1;2;3";

        // when
        String[] result = delimiterParser.parse(input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 빈_문자열이_들어올_경우_예외를_발생시킨다(){
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> delimiterParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_INPUT);
    }

    @Test
    void 커스텀_구분자가_비어있는_경우_예외를_발생시킨다(){
        // given
        String input = "//\n1,2,3";

        // when & then
        assertThatThrownBy(() -> delimiterParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_DELIMITER);
    }

    @Test
    void 커스텀_구분자_형식이_잘못된_경우_예외를_발생시킨다(){
        // given
        String input = "//;1;2;3";

        // when & then
        assertThatThrownBy(() -> delimiterParser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_CUSTOM_FORMAT);
    }
}
