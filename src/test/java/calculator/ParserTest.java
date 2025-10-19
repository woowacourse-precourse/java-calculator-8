package calculator;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.parser.DelimiterStringParser;
import org.junit.jupiter.api.Test;

class ParserTest {

    @Test
    void parse_커스텀_구분자로_공백이_가능하다() {
        DelimiterStringParser delimiterStringParser = new DelimiterStringParser();
        String input = "// \\n1 2 3,4:5";

        assertThatNoException().isThrownBy(() -> delimiterStringParser.parse(input));
    }

    @Test
    void parse_커스텀_구분자가_숫자인_경우_예외가_발생한다() {
        DelimiterStringParser delimiterStringParser = new DelimiterStringParser();
        String input = "//1\\n1,2,3,4:5";

        assertThatThrownBy(() -> delimiterStringParser.parse(input)).isInstanceOf(IllegalArgumentException.class);
    }
}