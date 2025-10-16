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
}
