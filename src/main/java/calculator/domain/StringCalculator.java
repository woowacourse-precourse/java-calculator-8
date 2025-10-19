package calculator.domain;

import static calculator.constant.ErrorMessage.DELIMITER_CANNOT_BE_AT_EDGE;

import calculator.domain.delimiter.Delimiter;
import calculator.domain.delimiter.Delimiters;
import calculator.input.InputParser;

public class StringCalculator {

    private static final String COMMA = ",";
    private static final String COLON = ":";
    private static final double ZERO = 0.0;

    private final String input;

    public StringCalculator(String input) {
        this.input = input;
    }

    public double sum() {
        String custom = InputParser.extractDelimiter(input);
        String body = InputParser.extractBody(input);

        if (body.isBlank()) {
            return ZERO;
        }

        validateBodyEdge(body, custom);

        Delimiters delimiters = createDelimiters(custom);
        String[] tokens = delimiters.splitBody(body);

        Numbers numbers = Numbers.of(tokens);
        return numbers.sum();
    }

    private void validateBodyEdge(String body, String custom){
        String trimmedBody = body.trim();

        String[] delimiters = getDelimiterArray(custom);
        for (String d : delimiters) {
            if (trimmedBody.startsWith(d) || trimmedBody.endsWith(d)){
                throw new IllegalArgumentException(DELIMITER_CANNOT_BE_AT_EDGE);
            }
        }
    }

    private String[] getDelimiterArray(String custom) {
        if (custom == null || custom.isEmpty()) {
            return new String[]{COMMA, COLON};
        }
        return new String[]{COMMA, COLON, custom};
    }

    private Delimiters createDelimiters(String custom) {
        if (custom == null || custom.isEmpty()) {
            return new Delimiters(new Delimiter[]{new Delimiter(COMMA), new Delimiter(COLON)});
        }
        return new Delimiters(new Delimiter[]{new Delimiter(COMMA), new Delimiter(COLON), new Delimiter(custom)});
    }
}
