package calculator.input.strategy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DelimiterStrategyFactoryTest {

    @Test
    @DisplayName("기본 전략 리스트를 반환한다")
    void 기본_전략_리스트_반환_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).isNotNull();
        assertThat(strategies).isNotEmpty();
    }

    @Test
    @DisplayName("기본 전략 리스트에 4개의 전략이 포함된다")
    void 기본_전략_개수_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).hasSize(4);
    }

    @Test
    @DisplayName("기본 전략 리스트에 DelimiterExtractor가 포함된다")
    void DelimiterExtractor_포함_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).anyMatch(s -> s instanceof DelimiterExtractor);
    }

    @Test
    @DisplayName("기본 전략 리스트에 JsonDelimiterStrategy가 포함된다")
    void JsonDelimiterStrategy_포함_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).anyMatch(s -> s instanceof JsonDelimiterStrategy);
    }

    @Test
    @DisplayName("DelimiterExtractor가 세 번째 전략이다")
    void DelimiterExtractor_세_번째_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies.get(2)).isInstanceOf(DelimiterExtractor.class);
    }

    @Test
    @DisplayName("JsonDelimiterStrategy가 네 번째 전략이다")
    void JsonDelimiterStrategy_네_번째_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies.get(3)).isInstanceOf(JsonDelimiterStrategy.class);
    }

    @Test
    @DisplayName("기본 전략 리스트에 CsvDelimiterStrategy가 포함된다")
    void CsvDelimiterStrategy_포함_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).anyMatch(s -> s instanceof CsvDelimiterStrategy);
    }

    @Test
    @DisplayName("기본 전략 리스트에 JsonFileDelimiterStrategy가 포함된다")
    void JsonFileDelimiterStrategy_포함_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies).anyMatch(s -> s instanceof JsonFileDelimiterStrategy);
    }

    @Test
    @DisplayName("CsvDelimiterStrategy가 첫 번째 전략이다")
    void CsvDelimiterStrategy_첫_번째_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies.get(0)).isInstanceOf(CsvDelimiterStrategy.class);
    }

    @Test
    @DisplayName("JsonFileDelimiterStrategy가 두 번째 전략이다")
    void JsonFileDelimiterStrategy_두_번째_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies.get(1)).isInstanceOf(JsonFileDelimiterStrategy.class);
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
    @DisplayName("매번 호출할 때마다 새로운 인스턴스를 반환한다")
    void 새로운_인스턴스_반환_테스트() {
        List<DelimiterStrategy> strategies1 = DelimiterStrategyFactory.defaultStrategies();
        List<DelimiterStrategy> strategies2 = DelimiterStrategyFactory.defaultStrategies();

        assertThat(strategies1).isNotSameAs(strategies2);
        assertThat(strategies1.get(0)).isNotSameAs(strategies2.get(0));
        assertThat(strategies1.get(1)).isNotSameAs(strategies2.get(1));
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

    @Test
    @DisplayName("기본 전략으로 JSON 형식을 감지할 수 있다")
    void JSON_형식_감지_테스트() {
        List<DelimiterStrategy> strategies = DelimiterStrategyFactory.defaultStrategies();
        String input = "{\"regex\":\",\",\"numbers\":\"1,2,3\"}";

        boolean hasCustom = strategies.stream()
                .anyMatch(s -> s.hasCustomDelimiter(input));

        assertThat(hasCustom).isTrue();
    }
}
