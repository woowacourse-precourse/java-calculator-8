package calculator.input.strategy;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;

public class BasicDelimiterStrategy implements DelimiterStrategy {

    @Override
    public boolean hasCustomDelimiter(String input) {
        return true;
    }

    @Override
    public ParseContext parse(String input) {
        return new ParseContext(
                new InputRecord(input),
                RegexFactory.getDefaultRegex()
        );
    }
}
