package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.domain.CustomDelimiter;
import calculator.domain.DefaultDelimiter;
import calculator.domain.Delimiter;
import calculator.domain.Numbers;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterNumbersParserTest {

    @Test
    @DisplayName("구분자 파싱 테스트")
    void parseDelimiterTest() {
        // given
        String input1 = "//;\\n1;2;3";
        String input2 = "1,2:3";

        // when
        Delimiter delimiter1 = calculator.util.DelimiterNumbersParser.parseDelimiter(input1);
        Delimiter delimiter2 = calculator.util.DelimiterNumbersParser.parseDelimiter(input2);

        // then
        assertThat(delimiter1).isExactlyInstanceOf(CustomDelimiter.class);
        assertThat(delimiter2).isExactlyInstanceOf(DefaultDelimiter.class);
    }

    @Test
    @DisplayName("숫자 파싱 테스트")
    void parseNumbersTest() {
        // given
        String input1 = "//;\\n1;2;3";
        String input2 = "1,2:3";
        Delimiter delimiter1 = calculator.util.DelimiterNumbersParser.parseDelimiter(input1);
        Delimiter delimiter2 = calculator.util.DelimiterNumbersParser.parseDelimiter(input2);

        // when
        Numbers numbers1 = calculator.util.DelimiterNumbersParser.parseNumbers(input1, delimiter1);
        Numbers numbers2 = calculator.util.DelimiterNumbersParser.parseNumbers(input2, delimiter2);

        // then
        assertThat(numbers1).isEqualTo(new Numbers(Set.of(1, 2, 3)));
        assertThat(numbers2).isEqualTo(new Numbers(Set.of(1, 2, 3)));
    }
}