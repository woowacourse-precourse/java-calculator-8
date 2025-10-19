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
}