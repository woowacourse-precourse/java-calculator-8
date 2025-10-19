package calculator.domain;

import calculator.domain.delimiter.Delimiter;
import calculator.domain.delimiter.Delimiters;
import calculator.input.InputParser;

public class StringCalculator {

    private static final Delimiter COMMA = new Delimiter(",");
    private static final Delimiter COLON = new Delimiter(":");

    private final String input;

    public StringCalculator(String input) {
        this.input = input;
    }

    public double sum() {
        String custom = InputParser.extractDelimiter(input);
        String body = InputParser.extractBody(input);

        if (body.isBlank()) {
            return 0.0;
        }

        Delimiters delimiters = createDelimiters(custom);
        String[] tokens = delimiters.splitBody(body);
        Numbers numbers = Numbers.of(tokens);

        return numbers.sum();
    }

    private Delimiters createDelimiters(String custom) {
        if (custom == null || custom.isEmpty()) {
            return new Delimiters(new Delimiter[]{COMMA, COLON});
        }
        return new Delimiters(new Delimiter[]{COMMA, COLON, new Delimiter(custom)});
    }
}
