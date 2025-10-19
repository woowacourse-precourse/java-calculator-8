package calculator.input.strategy;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;
import calculator.util.FileLoader;

public class CsvDelimiterStrategy implements DelimiterStrategy {
    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.trim().endsWith(".csv");
    }

    @Override
    public ParseContext parse(String input) {
        String fileName = input.trim();
        String csvContent = FileLoader.load(fileName);

        csvContent = csvContent.replaceAll("\\s+", "");

        return new ParseContext(
                new InputRecord(csvContent),
                RegexFactory.getCustomRegex(",")
        );
    }
}
