package calculator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CustomDelimiterParserTest {

    private final CustomDelimiterParser parser = new CustomDelimiterParser();

    @Test
    @DisplayName("//와 \\n 사이의 문자를 커스텀 구분자로 추출한다")
    void extractCustomDelimiter() {
        String input = "//;\n1;2;3";
        CustomDelimiterParser.ParsedInput result = parser.parse(input);

        assertThat(result.getDelimiter()).isEqualTo(";");
        assertThat(result.getBody()).isEqualTo("1;2;3");
    }

    @Test
    @DisplayName("커스텀 구분자가 숫자인 경우 예외 발생")
    void delimiterIsNumberThrowsException() {
        String input = "//1\n1;2;3";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자는 구분자로 사용할 수 없습니다");
    }

    @Test
    @DisplayName("커스텀 구분자의 길이가 1이 아닌 경우 예외 발생")
    void delimiterLengthMoreThanOneThrowsException() {
        String input = "//;;\n1;2;3";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자는 한 글자만 가능합니다");
    }

    @Test
    @DisplayName("\\n으로 분리되지 않은 경우 예외 발생")
    void noLineBreakThrowsException() {
        String input = "//;123";

        assertThatThrownBy(() -> parser.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력 문자열 형식이 잘못되었습니다");
    }

    @Test
    @DisplayName("커스텀 구분자에 특수문자가 포함된 경우 경고 출력")
    void specialCharacterDelimiterShowsWarning() {
        String input = "//*\n1*2*3";

        CustomDelimiterParser.ParsedInput result = parser.parse(input);

        assertThat(result.getDelimiter()).isEqualTo("*");
        assertThat(result.getBody()).isEqualTo("1*2*3");
    }
}
