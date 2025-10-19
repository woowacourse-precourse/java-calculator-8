package calculator.input.strategy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterStrategyFactoryTest {

    @Test
    @DisplayName("기본 전략 리스트를 반환한다")
    void 기본_전략_리스트_반환_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).isNotNull();
        assertThat(strategies).isNotEmpty();
    }

    @Test
    @DisplayName("기본 전략 리스트에 DelimiterExtractor가 포함된다")
    void DelimiterExtractor_포함_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).anyMatch(s -> s instanceof DelimiterExtractor);
    }

    @Test
    @DisplayName("DelimiterExtractor가 첫 번째 전략이다")
    void DelimiterExtractor_첫_번째_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies.get(0)).isInstanceOf(DelimiterExtractor.class);
    }

    @Test
    @DisplayName("반환된 리스트는 불변 리스트이다")
    void 불변_리스트_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).isInstanceOf(List.class);
        assertThatThrownBy(() -> strategies.add(new DelimiterExtractor()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("기본 전략들은 모두 DelimiterStrategy 인터페이스를 구현한다")
    void DelimiterStrategy_인터페이스_구현_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).allMatch(s -> s instanceof DelimiterStrategy);
    }

    @Test
    @DisplayName("기본 전략으로 DelimiterExtractor 형식을 감지할 수 있다")
    void DelimiterExtractor_형식_감지_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();
        String input = "//;\\n1;2;3";

        boolean hasCustom = strategies.stream()
                .anyMatch(s -> s.hasCustomDelimiter(input));

        assertThat(hasCustom).isTrue();
    }

}
