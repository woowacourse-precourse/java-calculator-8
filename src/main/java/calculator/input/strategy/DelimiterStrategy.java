package calculator.input.strategy;

import calculator.parsing.ParseContext;

public interface DelimiterStrategy {
    boolean hasCustomDelimiter(String input);

    ParseContext parse(String input);
}
