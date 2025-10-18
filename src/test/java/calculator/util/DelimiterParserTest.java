package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.CustomDelimiter;
import calculator.domain.DefaultDelimiter;
import calculator.domain.Delimiter;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class DelimiterParserTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "//;\\n1;2;3",
            "//;;;\\n1;;;2;;;3",
            "//;\\n1",
            "//가\\n1가2가3"
    })
    @DisplayName("커스텀 구분자 파싱 성공")
    void parseCustomDelimiterTest(String input) {
        // given
        // when
        Delimiter delimiter = DelimiterParser.parseDelimiter(input);

        // then
        assertThat(delimiter).isExactlyInstanceOf(CustomDelimiter.class);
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
        Delimiter delimiter = DelimiterParser.parseDelimiter(input);

        // then
        assertThat(delimiter).isExactlyInstanceOf(DefaultDelimiter.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "/;\\n1;2;3",
            "1;2;3",
            ""
    })
    @DisplayName("구분자 파싱 실패")
    void parseDelimiterFailTest(String input) {
        assertThatThrownBy(() -> DelimiterParser.parseDelimiter(input)).isExactlyInstanceOf(IllegalArgumentException.class);
    }
}