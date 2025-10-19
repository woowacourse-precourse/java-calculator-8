package calculator.input.strategy;

import java.util.List;

public class DelimiterStrategyFactory {
    public static List<DelimiterStrategy> defaultStrategies() {
        final JsonDelimiterStrategy jsonDelimiterStrategy = new JsonDelimiterStrategy();

        return List.of(
                new CsvDelimiterStrategy(),
                new JsonFileDelimiterStrategy(jsonDelimiterStrategy),
                new DelimiterExtractor(),
                jsonDelimiterStrategy
        );
    }
}
