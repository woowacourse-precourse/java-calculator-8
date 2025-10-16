package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class ParserTest {

    @Test
    void parse_커스텀_구분자로_공백이_가능하다() {
        Parser parser = new Parser();
        String input = "// \\n1 2 3,4:5";

        List<NumberValue> result = parser.parse(input);
        assertThat(result).containsExactly(new NumberValue("1"), new NumberValue("2"), new NumberValue("3"),
                new NumberValue("4"),
                new NumberValue("5"));
    }

    @Test
    void parse_커스텀_구분자가_숫자인_경우_예외가_발생한다() {
        Parser parser = new Parser();
        String input = "//1\\n1,2,3,4:5";

        assertThatThrownBy(() -> parser.parse(input)).isInstanceOf(IllegalArgumentException.class);
    }
}