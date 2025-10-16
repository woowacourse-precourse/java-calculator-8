package calculator.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ParsingTest {
    @Test
    void 빈_문자얼_0으로_변환() {
        Parsing parser = new Parsing("");
        Numbers numbers = parser.parsingString();
        int sum = numbers.sum();
        assertThat(sum).isEqualTo(0);
    }

    @Test
    void 쉼표_구분자_파싱() {
        Parsing parser = new Parsing("1,2");
        Numbers numbers = parser.parsingString();
        int sum = numbers.sum();
        assertThat(sum).isEqualTo(3);
    }

    @Test
    void 클론_구분자_파싱() {
        Parsing parser = new Parsing("1:2");
        Numbers numbers = parser.parsingString();
        int sum = numbers.sum();
        assertThat(sum).isEqualTo(3);
    }
}
