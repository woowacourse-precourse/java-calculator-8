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

        List<Operand> result = parser.parse(input);
        assertThat(result).containsExactly(new Operand("1"), new Operand("2"), new Operand("3"), new Operand("4"),
                new Operand("5"));
    }

    @Test
    void parse_커스텀_구분자가_숫자인_경우_예외가_발생한다() {
        Parser parser = new Parser();
        String input = "//1\\n1,2,3,4:5";

        assertThatThrownBy(() -> parser.parse(input)).isInstanceOf(IllegalArgumentException.class);
    }
}