package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
class DelimiterTest {

    @Test
    @DisplayName("커스텀 구분자 찾기 테스트")
    void 커스텀_구분자_찾기_테스트() {
        // give
        String testData = "\\\\s\\n";
        String testData2 = "\\ \\n";
        String testData3 = "\\\\\\\\n\\n";

        // when
        String customDelimiter = Delimiter.findCustomDelimiter(testData);
        String customDelimiter2 = Delimiter.findCustomDelimiter(testData2);
        String customDelimiter3 = Delimiter.findCustomDelimiter(testData3);

        // then
        assertThat(customDelimiter).isEqualTo("s");
        assertThat(customDelimiter2).isEqualTo(" ");
        assertThat(customDelimiter3).isEqualTo("\\\\n");
    }


    @Test
    @DisplayName("커스텀 구분자 유무 테스트")
    void 커스텀_구분자_유무_테스트() {
        // given
        String uesCustomDelimiter = "\\\\3\\n";
        String notUseCustomDelimiter = "\\2\\n";

        // when
        boolean existsCustomDelimiter = Delimiter.isExistsCustomDelimiter(uesCustomDelimiter);
        boolean nonExistCustomDelimiter = Delimiter.isExistsCustomDelimiter(notUseCustomDelimiter);

        // then
        assertThat(existsCustomDelimiter).isTrue();
        assertThat(nonExistCustomDelimiter).isFalse();
    }
}