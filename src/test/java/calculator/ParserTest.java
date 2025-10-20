package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ParserTest {
    @DisplayName("커스텀 구분자를 포함한 문자열 파싱")
    @Test
    void parseCustomDelimiter() {
        Parser parser = new Parser();
        String input = "//;\\n1;2;3";

        List<PositiveNumber> result = parser.parse(input);

        assertThat(result).hasSize(3);
        assertThat(result.get(0).getNumber()).isEqualTo(1);
        assertThat(result.get(1).getNumber()).isEqualTo(2);
        assertThat(result.get(2).getNumber()).isEqualTo(3);
    }

    @DisplayName("기본 구분자를 포함한 문자열 파싱")
    @Test
    void parseDefaultDelimiter() {
        Parser parser = new Parser();
        String input = "1:2,3";

        List<PositiveNumber> result = parser.parse(input);

        assertThat(result).hasSize(3);
        assertThat(result.get(0).getNumber()).isEqualTo(1);
        assertThat(result.get(1).getNumber()).isEqualTo(2);
        assertThat(result.get(2).getNumber()).isEqualTo(3);

    }
}
