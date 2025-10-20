package calculator.input.strategy;

import java.util.List;

public class DelimiterStrategyFactory {
    public static List<DelimiterStrategy> defaultStrategies() {
        return List.of(
                new DelimiterExtractor(),
                new BasicDelimiterStrategy()
        );
    }
}
