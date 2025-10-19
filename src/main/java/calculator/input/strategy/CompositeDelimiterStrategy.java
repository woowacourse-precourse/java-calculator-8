package calculator.input.strategy;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;

import java.util.List;

public class CompositeDelimiterStrategy implements DelimiterStrategy {
    private final List<DelimiterStrategy> strategies;

    public CompositeDelimiterStrategy(List<DelimiterStrategy> strategies) {
        this.strategies = strategies;
    }

    @Override
    public boolean hasCustomDelimiter(String input) {
        return strategies.stream().anyMatch(s -> s.hasCustomDelimiter(input));
    }

    @Override
    public ParseContext parse(String input) {
        for (DelimiterStrategy strategy : strategies) {
            if (strategy.hasCustomDelimiter(input)) {
                return strategy.parse(input);
            }
        }
        return new ParseContext(new InputRecord(input));
    }
}
