package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class DelimiterTest {

    @ValueSource(strings = {"1,2,3", ""})
    @ParameterizedTest(name = "입력: {0}")
    void 기본_구분자_객체_생성(final String input) {
        // when
        final Delimiter delimiter = new Delimiter(input);

        // then
        assertThat(delimiter.getPattern()).isEqualTo("\\Q,\\E|\\Q:\\E");
        assertThat(delimiter.getCalculation()).isEqualTo(input);
    }

    @Test
    void 커스텀_구분자_객체_생성() {
        // given
        final String input = "//;\\n1;2;3";

        // when
        final Delimiter delimiter = new Delimiter(input);

        // then
        assertThat(delimiter.getPattern()).isEqualTo("\\Q,\\E|\\Q:\\E|\\Q;\\E");
        assertThat(delimiter.getCalculation()).isEqualTo("1;2;3");
    }

    @ValueSource(strings = {
            "1,2,3", "1:2:3", "1,2:3",
            "//;\\n1;2;3", "//;\\n1,2;3", "//;\\n1:2;3", "//;\\n1,2:3", "//[\\n1[2[3", "//aa\\n1aa2aa3"
    })
    @ParameterizedTest(name = "입력: {0}")
    void 입력_값에서_계산_대상_분리(final String input) {
        // given
        final Delimiter delimiter = new Delimiter(input);

        // when
        final List<String> numbers = delimiter.parseNumbers();

        // then
        assertThat(numbers).hasSize(3);
        assertThat(numbers.get(0)).isEqualTo("1");
        assertThat(numbers.get(1)).isEqualTo("2");
        assertThat(numbers.get(2)).isEqualTo("3");
    }

    @NullSource
    @ParameterizedTest(name = "입력: {0}")
    void 예외_입력_값이_NULL일_경우(final String input) {
        // when & then
        assertThatThrownBy(() -> new Delimiter(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력 값이 null 일 수 없습니다.");
    }

    @Test
    void 예외_커스텀_구분자가_빈_값일_경우() {
        // given
        final String input = "//\\n1;2;3";

        // when & then
        assertThatThrownBy(() -> new Delimiter(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("커스텀 구분자가 빈 값일 수 없습니다.");
    }

    @ValueSource(strings = {"1,,2,3", "1::2:3", "//;\\n1;;2;3", "//;\\n1,,2;3", "//;\\n1::2;3"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_구분자가_연속으로_나올_경우(final String input) {
        // given
        final Delimiter delimiter = new Delimiter(input);

        // when & then
        assertThatThrownBy(delimiter::parseNumbers)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자가 연속으로 나올 수 없습니다.");
    }

    @ValueSource(strings = {",,", "::", ",:", "//;\\n;;", "//;\\n,;", "//;\\n:;"})
    @ParameterizedTest(name = "입력: {0}")
    void 예외_구분자만_있는_경우(final String input) {
        // given
        final Delimiter delimiter = new Delimiter(input);

        // when & then
        assertThatThrownBy(delimiter::parseNumbers)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("계산 할 대상을 찾을 수 없습니다.");
    }
}