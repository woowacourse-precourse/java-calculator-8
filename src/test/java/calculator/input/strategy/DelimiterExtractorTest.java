package calculator.input.strategy;

import calculator.parsing.ParseContext;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DelimiterExtractorTest {

    private final DelimiterExtractor extractor = new DelimiterExtractor();

    @Test
    @DisplayName("커스텀 구분자가 있는지 확인한다")
    void 커스텀_구분자_존재_확인_테스트() {
        boolean result = extractor.hasCustomDelimiter("//;\\n1;2;3");

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("커스텀 구분자가 없는 입력을 확인한다")
    void 커스텀_구분자_없음_확인_테스트() {
        boolean result = extractor.hasCustomDelimiter("1,2,3");

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("구분자 접두사만 있고 구분자가 없는 경우 false를 반환한다")
    void 구분자_접두사만_있는_경우_테스트() {
        boolean result = extractor.hasCustomDelimiter("//");

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("커스텀 구분자와 숫자 부분을 파싱한다")
    void 커스텀_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//;\\n1;2;3");

        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("세미콜론 커스텀 구분자를 파싱한다")
    void 세미콜론_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//;\\n1;2");

        assertThat(result.inputRecord().raw()).isEqualTo("1;2");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("별표 커스텀 구분자를 파싱한다")
    void 별표_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//*\\n1*2*3");

        assertThat(result.inputRecord().raw()).isEqualTo("1*2*3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q*\\E");
    }

    @Test
    @DisplayName("파이프 커스텀 구분자를 파싱한다")
    void 파이프_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//|\\n1|2|3");

        assertThat(result.inputRecord().raw()).isEqualTo("1|2|3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q|\\E");
    }

    @Test
    @DisplayName("커스텀 구분자만 있고 숫자가 없는 경우를 파싱한다")
    void 숫자_없는_커스텀_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//;\\n");

        assertThat(result.inputRecord().raw()).isEmpty();
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("숫자 하나만 있는 커스텀 구분자 입력을 파싱한다")
    void 숫자_하나_커스텀_구분자_파싱_테스트() {
        ParseContext result = extractor.parse("//;\\n1");

        assertThat(result.inputRecord().raw()).isEqualTo("1");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("긴 숫자 문자열과 커스텀 구분자를 파싱한다")
    void 긴_숫자_문자열_파싱_테스트() {
        ParseContext result = extractor.parse("//;\\n1;2;3;4;5;6;7;8;9;10");

        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3;4;5;6;7;8;9;10");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }
}
