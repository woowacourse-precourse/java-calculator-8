package calculator.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class StringParserTest {

    @Test
    void empty_string_returns_empty_tokens() {
        var parser = new StringParser();
        assertThat(parser.parse("")).isEmpty();
        assertThat(parser.parse("   ")).isEmpty();
    }

    @Test
    void comma_and_colon_as_default_delimiters() {
        var parser = new StringParser();
        assertThat(parser.parse("1,2:3")).containsExactly(1, 2, 3);
        assertThat(parser.parse("0,10:20")).containsExactly(0, 10, 20);
    }

    @Test
    void custom_single_char_delimiter_parsing() {
        var parser = new StringParser();
        assertThat(parser.parse("//;\n1;2;3"))
                .containsExactly(1, 2, 3);
    }

    @Test
    void custom_header_missing_newline_is_invalid() {
        var p = new StringParser();
        assertThatThrownBy(() -> p.parse("//;1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[형식오류] 커스텀 구분자 형식: //<d>\\n");
    }

    @Test
    void custom_header_multi_char_is_invalid() {
        var p = new StringParser();
        assertThatThrownBy(() -> p.parse("//;;\n1;2"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[형식오류] 커스텀 구분자 형식: //<d>\\n");
    }

    @Test
    void custom_header_with_literal_backslash_n_is_invalid() {
        var p = new StringParser();
        assertThatThrownBy(() -> p.parse("//;\\n1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[형식오류] 커스텀 구분자 형식: //<d>\\n");
    }

    @Test
    void custom_header_with_empty_body_means_zero() {
        var p = new StringParser();
        assertThat(p.parse("//;\n")).isEmpty();
    }
}