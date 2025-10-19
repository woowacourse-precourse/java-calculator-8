package calculator.parsing;

import calculator.validation.NumberParser;
import java.util.Arrays;

public class InputParser {
    private final ParseContext parseContext;
    private final NumberParser numberParser;

    public InputParser(ParseContext parseContext, NumberParser numberParser) {
        this.parseContext = parseContext;
        this.numberParser = numberParser;
    }

    private String getRegex() {
        return "[" + parseContext.regexRecord().regex() + "]";
    }

    public int parseAndCompute() {
        String raw = parseContext.inputRecord().raw();

        if (raw == null || raw.trim().isEmpty()) {
            return 0;
        }

        int result = Arrays.stream(raw.split(getRegex()))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .mapToInt(numberParser::parse)
                .sum();

        return result;
    }

}