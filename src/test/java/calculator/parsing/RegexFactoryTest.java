package calculator.parsing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RegexFactoryTest {

    @Test
    @DisplayName("기본 정규식은 쉼표와 콜론을 포함한다")
    void 기본_정규식_테스트() {
        RegexRecord result = RegexFactory.getDefaultRegex();

        assertThat(result.regex()).isEqualTo(",|:");
    }

    @Test
    @DisplayName("커스텀 정규식으로 특수문자를 생성한다")
    void 특수문자_커스텀_정규식_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex("#");

        assertThat(result.regex()).isEqualTo("\\Q#\\E");
    }

    @Test
    @DisplayName("커스텀 정규식으로 빈 문자열을 생성한다")
    void 빈_문자열_커스텀_정규식_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex("");

        assertThat(result.regex()).isEqualTo("\\Q\\E");
    }

    @Test
    @DisplayName("커스텀 정규식으로 공백을 생성한다")
    void 공백_커스텀_정규식_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex(" ");

        assertThat(result.regex()).isEqualTo("\\Q \\E");
    }

    @Test
    @DisplayName("커스텀 정규식으로 여러 문자를 생성한다")
    void 여러_문자_커스텀_정규식_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex(";;;");

        assertThat(result.regex()).isEqualTo("\\Q;;;\\E");
    }

    @Test
    @DisplayName("커스텀 정규식으로 숫자를 생성한다")
    void 숫자_커스텀_정규식_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex("123");

        assertThat(result.regex()).isEqualTo("\\Q123\\E");
    }

    @Test
    @DisplayName("기본 정규식은 항상 동일한 값을 반환한다")
    void 기본_정규식_일관성_테스트() {
        RegexRecord result1 = RegexFactory.getDefaultRegex();
        RegexRecord result2 = RegexFactory.getDefaultRegex();

        assertThat(result1.regex()).isEqualTo(result2.regex());
    }

    @Test
    @DisplayName("기본 정규식과 커스텀 정규식은 다르다")
    void 기본_커스텀_정규식_비교_테스트() {
        RegexRecord defaultRegex = RegexFactory.getDefaultRegex();
        RegexRecord customRegex = RegexFactory.getCustomRegex(";");

        assertThat(defaultRegex.regex()).isNotEqualTo(customRegex.regex());
    }

    @Test
    @DisplayName("커스텀 정규식은 기본 구분자를 포함하지 않는다")
    void 커스텀_정규식_기본_구분자_미포함_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex(";");

        assertThat(result.regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("여러 구분자를 받아서 OR 패턴으로 결합한다")
    void 여러_구분자_결합_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex(",", ";");

        assertThat(result.regex()).isEqualTo("\\Q,\\E|\\Q;\\E");
    }

    @Test
    @DisplayName("세 개의 구분자를 받아서 OR 패턴으로 결합한다")
    void 세_개_구분자_결합_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex(",", ";", ":");

        assertThat(result.regex()).isEqualTo("\\Q,\\E|\\Q;\\E|\\Q:\\E");
    }

    @Test
    @DisplayName("구분자가 없으면 빈 문자열을 반환한다")
    void 구분자_없음_테스트() {
        RegexRecord result = RegexFactory.getCustomRegex();

        assertThat(result.regex()).isEmpty();
    }
}
