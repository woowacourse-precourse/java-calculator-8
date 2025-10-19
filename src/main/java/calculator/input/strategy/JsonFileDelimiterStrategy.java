package calculator.input.strategy;

import calculator.parsing.ParseContext;
import calculator.util.FileLoader;

public class JsonFileDelimiterStrategy implements DelimiterStrategy {

    private final JsonDelimiterStrategy delimiterStrategy;

    public JsonFileDelimiterStrategy(JsonDelimiterStrategy delimiterStrategy) {
        this.delimiterStrategy = delimiterStrategy;
    }

    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.trim().endsWith(".json");
    }

    @Override
    public ParseContext parse(String input) {
        String fileName = input.trim();
        String jsonContent = FileLoader.load(fileName);
        return delimiterStrategy.parse(jsonContent);
    }
}
