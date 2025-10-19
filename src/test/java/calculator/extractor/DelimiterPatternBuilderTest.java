package calculator.extractor;

import calculator.domain.CustomDelimiter;
import calculator.domain.Delimiter;
import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterPatternBuilderTest {

    private final DelimiterPatternBuilder builder = new DelimiterPatternBuilder();

    @DisplayName("커스텀 구분자로 한번에 숫자 분할 하기 위한 동적 정규 표현식을 반환 한다")
    @Test
    void test() {
        // given
        List<Delimiter> list = new ArrayList<>();
        list.add(new CustomDelimiter("["));
        list.add(new CustomDelimiter("%"));

        // when
        String pattern = builder.buildRegexPattern(list);

        // then
        Assertions.assertThat(pattern).isEqualTo("[\\Q[\\E\\Q%\\E]");
    }

}