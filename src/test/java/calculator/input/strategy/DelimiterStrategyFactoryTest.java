package calculator.input.strategy;

import static org.assertj.core.api.Assertions.assertThat;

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
    @DisplayName("기본 전략들은 모두 DelimiterStrategy 인터페이스를 구현한다")
    void DelimiterStrategy_인터페이스_구현_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).allMatch(s -> s instanceof DelimiterStrategy);
    }


}
