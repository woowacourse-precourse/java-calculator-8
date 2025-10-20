package calculator.parser.util;

import calculator.exception.IllegalArgumentExceptionEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TokenizerTest {
    @Test
    @DisplayName("커스텀 선언이 없으면 기본 구분자(, :)만으로 분리")
    void tokenize_defaultOnly() throws Exception {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("1,2:3", List.of());
        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("실제 개행 헤더 //;\\n 을 제거하고 커스텀 ; 로 분리")
    void tokenize_withRealNewlineHeader() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("//;\n1;2;3", List.of(';'));
        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("리터럴 \\n 헤더 //;\\n 를 제거하고 커스텀 ; 로 분리")
    void tokenize_withLiteralBackslashNHeader() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("//;\\n1;2;3", List.of(';'));
        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("여러 줄 커스텀 선언을 모두 제거하고 기본+커스텀으로 분리")
    void tokenize_multiHeaders() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("//;\n//|\n1;2|3,4:5", List.of(';', '|'));
        assertThat(tokens).containsExactly("1", "2", "3", "4", "5");
    }

    @Test
    @DisplayName("CRLF(\\r\\n) 개행도 정상 처리")
    void tokenize_crlfHeader() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("//;\r\n1;2;3", List.of(';'));
        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("입력이 null이면 빈 리스트 반환")
    void tokenize_nullInput() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize(null, List.of());
        assertThat(tokens).isEmpty();
    }

    @Test
    @DisplayName("입력이 빈 문자열이면 빈 리스트 반환")
    void tokenize_emptyInput() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("", List.of());
        assertThat(tokens).isEmpty();
    }

    @Test
    @DisplayName("커스텀 구분자 없이도 기본 구분자만으로 분리 가능")
    void tokenize_noCustomList() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        List<String> tokens = t.tokenize("10,20:30", null);
        assertThat(tokens).containsExactly("10", "20", "30");
    }

    @Test
    @DisplayName("본문에 // 선언이 다시 나오면 INVALID_CHARACTER 예외")
    void throw_whenHeaderAppearsInBody_afterRemoval_realNewline() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        String input = "//;\n1;2//x\n3";
        assertThatThrownBy(() -> t.tokenize(input, List.of(';')))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }

    @Test
    @DisplayName("본문에 리터럴 \\n 형태의 선언이 나오면 INVALID_CHARACTER 예외")
    void throw_whenHeaderAppearsInBody_afterRemoval_literalN() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        String input = "//;\\n1;2//x\\n3";
        assertThatThrownBy(() -> t.tokenize(input, List.of(';')))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }

    @Test
    @DisplayName("null 입력은 빈 리스트 반환")
    void nullInput_returnsEmpty() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        assertThat(t.tokenize(null, List.of())).isEmpty();
    }

    @Test
    @DisplayName("빈 문자열 입력은 빈 리스트 반환")
    void emptyInput_returnsEmpty() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        assertThat(t.tokenize("", List.of())).isEmpty();
    }

    @Test
    @DisplayName("커스텀 구분자 리스트가 null이어도 기본 구분자로 분리")
    void nullCustomList_usesDefaultOnly() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        assertThat(t.tokenize("10,20:30", null))
                .containsExactly("10", "20", "30");
    }

    @Test
    @DisplayName("커스텀 구분자 리스트가 비어 있어도 기본 구분자로 분리")
    void emptyCustomList_usesDefaultOnly() {
        Tokenizer t = new Tokenizer(",:", "//", "\\n");
        assertThat(t.tokenize("7,8:9", List.of()))
                .containsExactly("7", "8", "9");
    }
}