package calculator.model.parser;


import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputParserTest {
    @Test
    @DisplayName("역행을 기준으로 정상적으로 파싱된다")
    void inputParserTest1() {
        String input = "//*\\n1*2*3";
        InputParser parser = new InputParser.Builder().from(input).build();
        assertThat(parser.getSeparator()).isEqualTo("*");
        assertThat(parser.getContent()).isEqualTo("1*2*3");
    }

    @Test
    @DisplayName("개행 이후 공백이 있더라도 trim으로 제거된다")
    void trimContentAfterNewline() {
        String input = "//,\\n  1,2,3  ";
        InputParser parser = new InputParser.Builder().from(input).build();
        assertThat(parser.getSeparator()).isEqualTo(",");
        assertThat(parser.getContent()).isEqualTo("1,2,3");
    }
}