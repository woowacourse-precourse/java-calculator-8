package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

final class Tokenizer {

    private static final Pattern DEFAULT_DELIMITER_PATTERN = Pattern.compile("[,:]");

    private Tokenizer() {}

    static List<String> tokenize(InputParser.ParsedInput parsedInput) {
        String numbers = parsedInput.numbers();
        if (numbers.isEmpty()) {
            return List.of();
        }

        Pattern delimiterPattern = parsedInput.hasCustomDelimiter()
                ? Pattern.compile(Pattern.quote(parsedInput.customDelimiter()))
                : DEFAULT_DELIMITER_PATTERN;

        return Arrays.stream(delimiterPattern.split(numbers, -1))
                .collect(Collectors.toList());
    }
}
