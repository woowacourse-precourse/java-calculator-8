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
    void 기본_구분자_파싱() {
        Parsing pasrserComma = new Parsing("1,2");
        assertThat(pasrserComma.parsingString().sum()).isEqualTo(3);

        Parsing parserColon = new Parsing("1:2");
        assertThat(parserColon.parsingString().sum()).isEqualTo(3);

        Parsing parserBoth = new Parsing("1:2,3");
        assertThat(parserBoth.parsingString().sum()).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_인식() {
        Parsing parser = new Parsing("//;\n");
        assertThat(parser.recognizeCustomDelimiter()).isEqualTo(";");
    }

    @Test
    void 커스텀_구분자_파싱() {
        Parsing parser = new Parsing("//;\n1;2");
        assertThat(parser.parsingCustomDelimiter().sum()).isEqualTo(3);
    }

    @Test
    void 모든_구분자_파싱() {
        Parsing parser = new Parsing("//;\n1;2,3:4");
        assertThat(parser.parsingAnyDelimiter().sum()).isEqualTo(10);
    }

}
