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
        return parseContext.regexRecord().regex();
    }

    public int parseAndCompute() {
        String raw = parseContext.inputRecord().raw();

        if (raw == null || raw.trim().isEmpty()) {
            return 0;
        }

        String[] tokens = raw.split(getRegex());
        validateTokens(tokens);

        return Arrays.stream(tokens)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .mapToInt(numberParser::parse)
                .sum();
    }

    private void validateTokens(String[] tokens) {
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();
            if (token.isEmpty() && i != 0 && i != tokens.length - 1) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
    }
}