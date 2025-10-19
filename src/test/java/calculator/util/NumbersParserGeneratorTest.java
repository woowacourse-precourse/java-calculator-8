package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.CustomNumbersParser;
import calculator.domain.DefaultNumbersParser;
import calculator.domain.NumbersParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumbersParserGeneratorTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "//;\\n1;2;3",
            "//;\\n1",
            "//가\\n1가2가3"
    })
    @DisplayName("커스텀 구분자 파싱 성공")
    void parseCustomDelimiterTest(String input) {
        // given
        // when
        NumbersParser numbersParser = NumbersParserGenerator.generate(input);

        // then
        assertThat(numbersParser).isExactlyInstanceOf(CustomNumbersParser.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "1",
            "1,2,3",
            "1:2:3",
            "1,2:3"
    })
    @DisplayName("기본 구분자 파싱 성공")
    void parseDefaultDelimiterTest(String input) {
        // given
        // when
        NumbersParser numbersParser = NumbersParserGenerator.generate(input);

        // then
        assertThat(numbersParser).isExactlyInstanceOf(DefaultNumbersParser.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "1;2;3",
            "/;\\n1;2;3",
            "//;;;\\n1;;;2;;;3"
    })
    @DisplayName("구분자 파싱 실패")
    void parseDelimiterFailTest(String input) {
        assertThatThrownBy(() -> NumbersParserGenerator.generate(input))
                .isExactlyInstanceOf(IllegalArgumentException.class);
    }
}