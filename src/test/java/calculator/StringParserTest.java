package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringParserTest {
    @Test
    @DisplayName("숫자만 문자열에 들어왔을 경우 그대로 반환한다.")
    void parse_oneNumber() {
        Numbers numbers = StringParser.parse("365");

        assertThat(numbers.sum()).isEqualTo(365);
    }

    @Test
    @DisplayName("기본 구분자로 문자를 분리한다.")
    void parse_stringWithDelimiter() {
        Numbers numbers = StringParser.parse("40,35:12,100");

        assertThat(numbers.sum()).isEqualTo(187);
    }

    @Test
    @DisplayName("커스텀 구분자로 문자를 분리한다.")
    void parse_stringWithCustomDelimiter() {
        Numbers numbers = StringParser.parse("//$\\n36$64");

        assertThat(numbers.sum()).isEqualTo(100);
    }

    @Test
    @DisplayName("기본 구분자와 커스텀 구분자가 있을 경우 함께 구분자로 사용하여 문자열을 분리한다.")
    void parse_stringWithDelimiterAndCustomDelimiter() {
        Numbers numbers = StringParser.parse("//?\\n25:50?25");

        assertThat(numbers.sum()).isEqualTo(100);
    }

    @Test
    @DisplayName("구분자에 없는 구분자를 입력할 경우 예외가 발생한다.")
    void calculate_withInvalidFormat_throwException() {
        assertThatThrownBy(() -> StringParser.parse("1?2:3"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> StringParser.parse("//;\\n1;2*3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("커스텀 구분자 구문이 틀렸을 경우 예외가 발생한다.")
    void parse_wrongCustomDelimiter_throwException() {
        assertThatThrownBy(() -> StringParser.parse("//\\n1;2:3"))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> StringParser.parse("//;\n1;2*3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
