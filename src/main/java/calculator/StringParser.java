package calculator;

public class StringParser {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public int[] parse(String processedInput) {
        Validator.validateCorrectInput(processedInput);

        String[] tokens = processedInput.split(DEFAULT_DELIMITER);
        Validator.validateNumberFormat(tokens);

        return parseToInt(tokens);
    }

    private int[] parseToInt(String[] tokens) {
        int[] intNumbers = new int[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].isEmpty()) continue;
            intNumbers[i] = parseWithValidation(tokens[i]);
        }
        return intNumbers;
    }

    private int parseWithValidation(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.INPUT_OVERFLOW);
        }
    }

}
