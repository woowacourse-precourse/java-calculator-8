package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterParserTest {

    @Test
    @DisplayName("커스텀 구분자가 없을 경우 기본 구분자(, :)만 반환한다")
    void defaultDelimitersOnly() {
        DelimiterParser parser = new DelimiterParser();
        Map.Entry<List<String>, String> result = parser.parse("1,2:3");

        assertThat(result.getKey()).containsExactly(",", ":");
        assertThat(result.getValue()).isEqualTo("1,2:3");
    }

    @Test
    @DisplayName("커스텀 구분자를 포함하면 해당 구분자를 추가로 반환한다")
    void customDelimiterAdded() {
        DelimiterParser parser = new DelimiterParser();
        Map.Entry<List<String>, String> result = parser.parse("//;\n1;2;3");

        assertThat(result.getKey()).containsExactly(",", ":", ";");
        assertThat(result.getValue()).isEqualTo("1;2;3");
    }

    @Test
    @DisplayName("커스텀 구분자가 2글자 이상이면 예외 발생")
    void invalidCustomDelimiterLength() {
        DelimiterParser parser = new DelimiterParser();
        assertThatThrownBy(() -> parser.parse("//;;\n1;2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("개행 문자 없이 //로만 시작하면 예외 발생")
    void invalidCustomDelimiterFormat() {
        DelimiterParser parser = new DelimiterParser();
        assertThatThrownBy(() -> parser.parse("//;1;2"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
