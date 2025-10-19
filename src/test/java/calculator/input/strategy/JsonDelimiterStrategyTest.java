package calculator.input.strategy;

import calculator.parsing.ParseContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JsonDelimiterStrategyTest {

    private JsonDelimiterStrategy strategy;

    @BeforeEach
    void setup() {
        strategy = new JsonDelimiterStrategy();
    }

    @Test
    @DisplayName("JSON 형식의 입력을 감지한다")
    void JSON_형식_감지_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("JSON 형식이 아닌 입력은 감지하지 않는다")
    void JSON_형식이_아닌_입력_테스트() {
        String input = "1,2,3";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("중괄호로 시작하지 않는 입력은 감지하지 않는다")
    void 중괄호_시작_안함_테스트() {
        String input = "regex\":\",\",\"numbers\":\"1,2,3\"}";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("중괄호로 끝나지 않는 입력은 감지하지 않는다")
    void 중괄호_끝_안함_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"";

        boolean result = strategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("JSON 입력에서 쉼표 구분자와 숫자를 파싱한다")
    void 쉼표_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 세미콜론 구분자와 숫자를 파싱한다")
    void 세미콜론_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\";\",\"numbers\":\"1;2;3\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 여러 구분자를 파싱한다")
    void 여러_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\",|;\",\"numbers\":\"1,2;3\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2;3");
        assertThat(result.regexRecord().regex()).contains("\\Q,\\E");
        assertThat(result.regexRecord().regex()).contains("\\Q;\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 특수 문자 구분자를 파싱한다")
    void 특수문자_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\"*\",\"numbers\":\"1*2*3\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1*2*3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q*\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 공백이 포함된 경우를 처리한다")
    void 공백_포함_JSON_파싱_테스트() {
        String input = "{ \"regex\" : \",\" , \"numbers\" : \"1,2,3\" }";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 숫자가 없는 경우를 파싱한다")
    void 숫자_없음_JSON_파싱_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\" \"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo(" ");
    }

    @Test
    @DisplayName("JSON 입력에서 큰 숫자들을 파싱한다")
    void 큰_숫자_JSON_파싱_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"100,200,300\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("100,200,300");
    }

    @Test
    @DisplayName("regex 필드가 없는 JSON은 예외를 발생시킨다")
    void regex_필드_없음_예외_테스트() {
        String input = "{\"numbers\":\"1,2,3\"}";

        assertThatThrownBy(() -> strategy.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("JSON 입력에서 필드를 찾을 수 없습니다");
    }

    @Test
    @DisplayName("numbers 필드가 없는 JSON은 예외를 발생시킨다")
    void numbers_필드_없음_예외_테스트() {
        String input = "{\"regex\":\",\"}";

        assertThatThrownBy(() -> strategy.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("JSON 입력에서 필드를 찾을 수 없습니다");
    }

    @Test
    @DisplayName("빈 JSON 객체는 예외를 발생시킨다")
    void 빈_JSON_예외_테스트() {
        String input = "{}";

        assertThatThrownBy(() -> strategy.parse(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("JSON 입력에서 필드를 찾을 수 없습니다");
    }

    @Test
    @DisplayName("JSON 입력에서 해시 구분자를 파싱한다")
    void 해시_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\"#\",\"numbers\":\"1#2#3\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1#2#3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q#\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 여러 종류의 구분자를 조합하여 파싱한다")
    void 복합_구분자_JSON_파싱_테스트() {
        String input = "{\"regex\":\",|;|:\",\"numbers\":\"1,2;3:4\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2;3:4");
        assertThat(result.regexRecord().regex()).contains("\\Q,\\E");
        assertThat(result.regexRecord().regex()).contains("\\Q;\\E");
        assertThat(result.regexRecord().regex()).contains("\\Q:\\E");
    }

    @Test
    @DisplayName("JSON 필드 순서가 바뀌어도 정상적으로 파싱한다")
    void 필드_순서_변경_JSON_파싱_테스트() {
        String input = "{\"numbers\":\"1,2,3\",\"regex\":\",\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("JSON 입력에서 숫자 하나만 있는 경우를 파싱한다")
    void 숫자_하나_JSON_파싱_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"42\"}";

        ParseContext result = strategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("42");
    }
}
