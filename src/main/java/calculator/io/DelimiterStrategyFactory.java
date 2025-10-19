package calculator.io;

import java.util.List;

public class DelimiterStrategyFactory {
    public static List<DelimiterStrategy> defaultStrategies() {
        return List.of(
                new DelimiterExtractor(),
                new JsonDelimiterStrategy(),
                new CsvDelimiterStrategy()
        );
    }
}
