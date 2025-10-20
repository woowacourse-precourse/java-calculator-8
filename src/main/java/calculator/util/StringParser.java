package calculator.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import calculator.model.Numbers;
import calculator.model.SplitResult;

public class StringParser {
    public final DelimiterExtractor delimiterExtractor = new DelimiterExtractor();

    public Numbers parse(String input) {
        SplitResult splitResult = delimiterExtractor.extract(input);
        String[] stringNumbers = splitResult.numberString().split(splitResult.delimiter());


        return new Numbers(stringNumbers);
    }
}