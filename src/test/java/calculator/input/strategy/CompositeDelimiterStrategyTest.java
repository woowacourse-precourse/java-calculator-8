package calculator.input.strategy;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.parsing.ParseContext;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CompositeDelimiterStrategyTest {

    private CompositeDelimiterStrategy compositeStrategy;

    @BeforeEach
    void setup() {
        List<DelimiterStrategy> strategies = new ArrayList<>();
        strategies.add(new DelimiterExtractor());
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
    @DisplayName("복잡한 DelimiterExtractor 형식을 파싱한다")
    void 복잡한_DelimiterExtractor_파싱_테스트() {
        String input = "//*\\n1*2*3*4*5";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1*2*3*4*5");
        assertThat(result.regexRecord().regex()).isEqualTo("\\Q*\\E");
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
    @DisplayName("커스텀 구분자가 없는 경우 기본 정규식을 사용한다")
    void 기본_정규식_사용_테스트() {
        String input = "1:2:3";

        ParseContext result = compositeStrategy.parse(input);

        assertThat(result.inputRecord().raw()).isEqualTo("1:2:3");
        assertThat(result.regexRecord().regex()).isEqualTo(",|:");
    }
}
