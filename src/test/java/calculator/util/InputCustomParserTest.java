package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputCustomParserTest {
    @Test
    @DisplayName("역행을 기준으로 정상적으로 파싱된다")
    void inputCustomParserTest1() {
        String input = "//*\n1*2*3";
        InputCustomParser parser = new InputCustomParser(input);
        assertThat(parser.getCustomSeparator()).isEqualTo("*");
        assertThat(parser.getContent()).isEqualTo("1*2*3");
    }

    @Test
    @DisplayName("개행 이후 공백이 있더라도 trim으로 제거된다")
    void trimContentAfterNewline() {
        String input = "//,\n  1,2,3  ";
        InputCustomParser parser = new InputCustomParser(input);
        assertThat(parser.getCustomSeparator()).isEqualTo(",");
        assertThat(parser.getContent()).isEqualTo("1,2,3");
    }
}