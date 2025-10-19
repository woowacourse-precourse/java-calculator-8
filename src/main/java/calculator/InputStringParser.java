package calculator;

import java.util.Arrays;
import java.util.Optional;

public class InputStringParser {

    private static final int CUSTOM_DELIMITER_PREFIX_LENGTH = 5;

    private final Delimiters delimiters;
    private final DelimiterExtractor delimiterExtractor;
    private final ParsedInputValidator parsedInputValidator;

    public InputStringParser() {
        this.delimiters = new Delimiters();
        this.delimiterExtractor = new DelimiterExtractor();
        this.parsedInputValidator = new ParsedInputValidator();
    }

    public PositiveNumbers parse(String rawInput) {

        if (rawInput.isEmpty()) {
            return PositiveNumbers.createDefault();
        }

        Optional<Character> delimiterOpt = delimiterExtractor.extract(rawInput);
        if (delimiterOpt.isPresent()) {
            delimiters.add(delimiterOpt.get());
            rawInput = rawInput.substring(CUSTOM_DELIMITER_PREFIX_LENGTH);
        }

        String[] splitInput = parsePositiveNumbers(rawInput, delimiters);

        return PositiveNumbers.create(splitInput);
    }

    private String[] parsePositiveNumbers(String rawInput, Delimiters delimiters) {

        String delimiterRegex = RegexFactory.createRegex(delimiters);

        String[] parsedInput = Arrays.stream(rawInput.split(delimiterRegex))
                .filter(s -> !s.isEmpty())
                .filter(s -> !s.equals("0"))
                .toArray(String[]::new);

        parsedInputValidator.validateOnlyDigit(parsedInput);
        parsedInputValidator.validateDelimiterCount(rawInput, parsedInput.length, delimiters);

        return parsedInput;
    }
}
