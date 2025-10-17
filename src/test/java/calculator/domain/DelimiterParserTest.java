package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DelimiterParserTest {

    @Test
    void 기본_구분자_쉼표와_콜론_분리() {
        String[] result = DelimiterParser.split("1,2:3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자_분리() {
        String[] result = DelimiterParser.split("//;\n1;2;3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 빈문자열은_빈_배열() {
        String[] result = DelimiterParser.split("");
        assertThat(result).isEmpty();
    }
}
