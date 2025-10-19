package calculator.extractor;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CustomDelimiterExtractorTest {

    private final CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();

    @Test
    @DisplayName("검증을 마치고 커스텀 구분자가 있는 경우 추출 한다")
    void parse_Delimiter() {
        // given
        String delimiter = "//;tr ";

        // when
        List<String> strings = customDelimiterExtractor.parseCustomDelimiter(delimiter);

        // then
        assertThat(strings).containsExactly(";", "t", "r", " ");
    }

}