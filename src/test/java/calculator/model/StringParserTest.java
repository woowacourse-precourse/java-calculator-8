package calculator.model;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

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
}