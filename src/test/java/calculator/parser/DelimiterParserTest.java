package calculator.parser;

import calculator.parser.DelimiterParser.ParseResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

class DelimiterParserTest {

    private DelimiterParser parser;

    @BeforeEach
    void setUp() {
        parser = new DelimiterParser();
    }

    @Test
    void 기본_구분자_쉼표와_콜론() {
        ParseResult result = parser.parse("1,2:3");

        assertThat(result.delimiter()).isEqualTo("[,:]");
        assertThat(result.numberString()).isEqualTo("1,2:3");
    }

    @Test
    void 커스텀_구분자_세미콜론() {
        ParseResult result = parser.parse("//;\n1;2;3");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote(";"));
        assertThat(result.numberString()).isEqualTo("1;2;3");
    }

    @Test
    void 커스텀_구분자_파이프() {
        ParseResult result = parser.parse("//|\n1|2|3");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote("|"));
        assertThat(result.numberString()).isEqualTo("1|2|3");
    }

    @Test
    void 커스텀_구분자_공백() {
        ParseResult result = parser.parse("// \n1 2 3");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote(" "));
        assertThat(result.numberString()).isEqualTo("1 2 3");
    }

    @Test
    void 커스텀_구분자_형식이지만_숫자만() {
        ParseResult result = parser.parse("//;\n1");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote(";"));
        assertThat(result.numberString()).isEqualTo("1");
    }

    @Test
    void 커스텀_구분자_형식이지만_빈_숫자_문자열() {
        ParseResult result = parser.parse("//;\n");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote(";"));
        assertThat(result.numberString()).isEmpty();
    }

    @Test
    void 커스텀_구분자_형식_불완전_개행_없음() {
        ParseResult result = parser.parse("//;1;2;3");

        // 커스텀 구분자 형식이 아니므로 기본 구분자 사용
        assertThat(result.delimiter()).isEqualTo("[,:]");
        assertThat(result.numberString()).isEqualTo("//;1;2;3");
    }

    @Test
    void 커스텀_구분자_부분_없음() {
        ParseResult result = parser.parse("//\n1,2,3");

        // 구분자 부분이 없으므로 기본 구분자 사용
        assertThat(result.delimiter()).isEqualTo("[,:]");
        assertThat(result.numberString()).isEqualTo("//\n1,2,3");
    }

    @Test
    void 빈_문자열() {
        ParseResult result = parser.parse("");

        assertThat(result.delimiter()).isEqualTo("[,:]");
        assertThat(result.numberString()).isEmpty();
    }

    @Test
    void 숫자만() {
        ParseResult result = parser.parse("5");

        assertThat(result.delimiter()).isEqualTo("[,:]");
        assertThat(result.numberString()).isEqualTo("5");
    }

    @Test
    void 커스텀_구분자_특수문자_점() {
        ParseResult result = parser.parse("//.\n1.2.3");

        assertThat(result.delimiter()).isEqualTo(Pattern.quote("."));
        assertThat(result.numberString()).isEqualTo("1.2.3");
    }
}
