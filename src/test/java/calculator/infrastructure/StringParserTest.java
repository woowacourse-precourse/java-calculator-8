package calculator.infrastructure;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringParserTest {

    @Test
    void 쉼표_기본_구분자_테스트() {
        List<String> result = StringParser.from("1,2,3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자_테스트() {
        List<String> result = StringParser.from("//;\\n1;2;3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자2개_테스트() {
        List<String> result = StringParser.from("//||\\n1||2||3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 커스텀_구분자_형식이_잘못_되었을_경우() {
        assertThatThrownBy(() -> StringParser.from("/;\\n1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("커스텀 구분자 형식이 잘못되었습니다.");
    }

    @Test
    void 커스텀_구분자가_마이너스일_경우() {
        List<String> result = StringParser.from("//-\\n1-2-3");
        assertThat(result).containsExactly("1", "2", "3");
    }

    @Test
    void 빈_입력은_기본값_0을_반환한다() {
        List<String> result = StringParser.from("");
        assertThat(result).containsExactly("0");
    }
}
