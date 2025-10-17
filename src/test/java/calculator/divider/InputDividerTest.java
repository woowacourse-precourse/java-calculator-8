package calculator.divider;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.domain.Delimiters;
import java.util.List;
import org.junit.jupiter.api.Test;

class InputDividerTest {

    @Test
    void 구분자에_의한_파싱을_검증한다() {
        // given
        String input = "1:2,3" ;
        Delimiters delimiters = new Delimiters();

        // when
        List<String> result = InputDivider.divideByParsers(delimiters, input);

        // then
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 인덱스에_의한_파싱을_검증한다() {
        // given
        String input = "//;\\n1:2;3" ;

        // when
        String result = InputDivider.divideByIndex(5, input);

        // then
        assertThat(result).isEqualTo("1:2;3");
    }
}
