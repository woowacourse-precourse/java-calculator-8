package calculator.extractor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.CustomDelimiter;
import calculator.domain.Delimiter;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberExtractorTest {

    private final NumberExtractor numberExtractor = new NumberExtractor();

    @Test
    @DisplayName("커스텀 구분자로 숫자를 분리 한다")
    void parse_Delimiter_Number() {

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        String number = "1;5;8%5";
        delimiters.add(new CustomDelimiter(";"));
        delimiters.add(new CustomDelimiter("%"));

        // when
        List<Long> longs = numberExtractor.parseNumber(delimiters, number);

        // then
        assertThat(longs).containsExactly(1L, 5L, 8L, 5L);
    }

    @Test
    @DisplayName("커스텀 구분자에 이스케이프 문자가 필요한 문자 가 있어도 숫자를 분리 한다")
    void parse_escape_Delimiter_Number() {

        // given
        List<Delimiter> delimiters = new ArrayList<>();
        String number = "1!2@3#4$5%6";
        delimiters.add(new CustomDelimiter("!"));
        delimiters.add(new CustomDelimiter("@"));
        delimiters.add(new CustomDelimiter("#"));
        delimiters.add(new CustomDelimiter("$"));
        delimiters.add(new CustomDelimiter("%"));

        // when
        List<Long> longs = numberExtractor.parseNumber(delimiters, number);

        // then
        assertThat(longs).containsExactly(1L, 2L, 3L, 4L, 5L, 6L);
    }

    @DisplayName("Long의 범위가 넘어오는 문자열이 들어오는 경우 예외 발생 한다")
    @Test
    void over_size_number() {
        // given
        List<Delimiter> delimiters = new ArrayList<>();
        delimiters.add(new CustomDelimiter("!"));
        String test = "9999999999999999999!9999999999999999999";

        // when - then
        assertThatThrownBy(() -> numberExtractor.parseNumber(delimiters, test))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력한 숫자의 범위가 너무 큽니다.");
    }
}