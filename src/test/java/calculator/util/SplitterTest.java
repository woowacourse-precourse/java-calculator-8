package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.model.Delimiters;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SplitterTest {
    @Test
    @DisplayName("기본 구분자로 구분되어있는 입력을 분리한다")
    void splitDefaultDelimiterTest() {
        // given
        String inputValue = "1,2:3";
        assertValue("", inputValue, List.of("1", "2", "3"));
    }

    @Test
    @DisplayName("커스텀 구분자로 구분되어있는 입력을 분리한다")
    void splitCustomDelimiterTest() {
        // given
        String inputValue = "1;)2;)3";
        assertValue(";)", inputValue, List.of("1", "2", "3"));
    }

    @Test
    @DisplayName("기본, 커스텀 구분자로 구분되어있는 입력을 분리한다")
    void splitDefaultAndCustomDelimiterTest() {
        // given
        String inputValue = "1,2;)3:4";
        assertValue(";)", inputValue, List.of("1", "2", "3", "4"));
    }

    @Test
    @DisplayName("구분자로 구분되어있는 입력을 분리할때 빈문자열은 제거한다")
    void splitDefaultAndCustomDelimiterTes1t() {
        // given
        String inputValue = "1,2;)3:4 ";
        assertValue(";)", inputValue, List.of("1", "2", "3", "4"));
    }

    private void assertValue(String customizeDelimiters, String inputValue,
                             List<String> expected) {
        Delimiters delimiters = Delimiters.of(customizeDelimiters);
        // when
        List<String> split = Splitter.split(inputValue, delimiters.getDelimiters());
        // then
        assertThat(split).isEqualTo(expected);
    }
}