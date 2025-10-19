package calculator.input.strategy;

import calculator.parsing.ParseContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CompositeDelimiterStrategyTest {

    private CompositeDelimiterStrategy compositeStrategy;

    @BeforeEach
    void setup() {
        List<DelimiterStrategy> strategies = new ArrayList<>();
        strategies.add(new DelimiterExtractor());
        strategies.add(new JsonDelimiterStrategy());
        compositeStrategy = new CompositeDelimiterStrategy(strategies);
    }

    @Test
    @DisplayName("DelimiterExtractor 형식의 커스텀 구분자를 감지한다")
    void DelimiterExtractor_형식_감지_테스트() {
        String input = "//;\\n1;2;3";

        boolean result = compositeStrategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("JSON 형식의 커스텀 구분자를 감지한다")
    void JSON_형식_감지_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        boolean result = compositeStrategy.hasCustomDelimiter(input);

        assertThat(result).isTrue();
    }

    @Test
    @DisplayName("일반 입력은 커스텀 구분자로 감지하지 않는다")
    void 일반_입력_감지_테스트() {
        String input = "1,2,3";

        boolean result = compositeStrategy.hasCustomDelimiter(input);

        assertThat(result).isFalse();
    }

    @Test
    @DisplayName("DelimiterExtractor 형식의 입력을 파싱한다")
    void DelimiterExtractor_형식_파싱_테스트() {
        String input = "//;\\n1;2;3";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("JSON 형식의 입력을 파싱한다")
    void JSON_형식_파싱_테스트() {
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q,\\E");
    }

    @Test
    @DisplayName("일반 입력을 기본 ParseContext로 파싱한다")
    void 일반_입력_파싱_테스트() {
        String input = "1,2,3";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2,3");
        assertThat(result.regexRecord().regex()).isEqualTo(",|:");
    }

    @Test
    @DisplayName("첫 번째 매칭되는 전략을 사용한다")
    void 첫_번째_전략_우선순위_테스트() {
        String input = "//;\\n1;2;3";

        ParseContext result = compositeStrategy.parse(input);

        // DelimiterExtractor가 먼저 매칭됨
        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("빈 전략 리스트로 생성된 경우 기본 ParseContext를 반환한다")
    void 빈_전략_리스트_테스트() {
        CompositeDelimiterStrategy emptyStrategy = new CompositeDelimiterStrategy(List.of());
        String input = "//;\\n1;2;3";

        boolean hasCustom = emptyStrategy.hasCustomDelimiter(input);
        ParseContext result = emptyStrategy.parse(input);

        assertThat(hasCustom).isFalse();
        assertThat(result.inputRecord().raw()).isEqualTo("//;\\n1;2;3");
    }

    @Test
    @DisplayName("여러 전략 중 JSON 전략이 매칭되는 경우")
    void JSON_전략_매칭_테스트() {
        String input = "{\"regex\":\";\",\"numbers\":\"1;2;3\"}";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q;\\E");
    }

    @Test
    @DisplayName("복잡한 DelimiterExtractor 형식을 파싱한다")
    void 복잡한_DelimiterExtractor_파싱_테스트() {
        String input = "//*\\n1*2*3*4*5";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1*2*3*4*5");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q*\\E");
    }

    @Test
    @DisplayName("복잡한 JSON 형식을 파싱한다")
    void 복잡한_JSON_파싱_테스트() {
        String input = "{\"regex\":\"#\",\"numbers\":\"10#20#30\"}";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("10#20#30");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q#\\E");
    }

    @Test
    @DisplayName("빈 문자열 입력을 처리한다")
    void 빈_문자열_입력_테스트() {
        String input = "";

        boolean hasCustom = compositeStrategy.hasCustomDelimiter(input);
        ParseContext result = compositeStrategy.parse(input);

        assertThat(hasCustom).isFalse();
        assertThat(result.inputRecord().raw()).isEmpty();
    }

    @Test
    @DisplayName("공백만 있는 입력을 처리한다")
    void 공백_입력_테스트() {
        String input = "   ";

        boolean hasCustom = compositeStrategy.hasCustomDelimiter(input);
        ParseContext result = compositeStrategy.parse(input);

        assertThat(hasCustom).isFalse();
        assertThat(result.inputRecord().raw()).isEqualTo("   ");
    }

    @Test
    @DisplayName("defaultStrategies로 생성된 전략을 사용한다")
    void defaultStrategies_사용_테스트() {
        CompositeDelimiterStrategy defaultStrategy = new CompositeDelimiterStrategy(
                DelimiterStrategyFactory.defaultStrategies()
        );

        String delimiterExtractorInput = "//;\\n1;2;3";
        String jsonInput = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        assertThat(defaultStrategy.hasCustomDelimiter(delimiterExtractorInput)).isTrue();
        assertThat(defaultStrategy.hasCustomDelimiter(jsonInput)).isTrue();
        assertThat(defaultStrategy.hasCustomDelimiter("1,2,3")).isFalse();
    }

    @Test
    @DisplayName("전략 순서에 따라 우선순위가 결정된다")
    void 전략_순서_우선순위_테스트() {
        // JSON 전략을 먼저 추가
        List<DelimiterStrategy> jsonFirstStrategies = List.of(
                new JsonDelimiterStrategy(),
                new DelimiterExtractor()
        );
        CompositeDelimiterStrategy jsonFirstStrategy = new CompositeDelimiterStrategy(jsonFirstStrategies);

        String delimiterInput = "//;\\n1;2;3";
        ParseContext result = jsonFirstStrategy.parse(delimiterInput);

        // DelimiterExtractor가 두 번째이지만 매칭되어 사용됨
        assertThat(result.inputRecord().raw()).isEqualTo("1;2;3");
    }

    @Test
    @DisplayName("JSON 여러 구분자 조합을 파싱한다")
    void JSON_여러_구분자_파싱_테스트() {
        String input = "{\"regex\":\",|;\",\"numbers\":\"1,2;3\"}";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1,2;3");
        assertThat(result.regexRecord().regex()).contains("\\Q,\\E");
        assertThat(result.regexRecord().regex()).contains("\\Q;\\E");
    }

    @Test
    @DisplayName("커스텀 구분자가 없는 경우 기본 정규식을 사용한다")
    void 기본_정규식_사용_테스트() {
        String input = "1:2:3";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1:2:3");
        assertThat(result.regexRecord().regex()).isEqualTo(",|:");
    }
}
