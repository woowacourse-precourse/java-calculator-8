package calculator;

import java.util.regex.Pattern;

public class StringAddCalculator {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_CLOSER = "\\n";

    public static int add(String input) {
        CalculatorValidator.checkInputIsNotNull(input);

        if (input.isEmpty()) {
            return 0;
        }

        DelimiterSpec spec = parseDelimiter(input);
        String[] tokens = spec.numbers.split(spec.regex, -1);

        int sum = 0;
        for (String token : tokens) {
            CalculatorValidator.checkTokenNotEmpty(token);
            CalculatorValidator.checkTokenHasNoWhitespace(token);
            CalculatorValidator.checkTokenIsInteger(token);

            int number = Integer.parseInt(token);
            CalculatorValidator.checkIsPositive(number);

            sum += number;
        }

        return sum;
    }

    private static DelimiterSpec parseDelimiter(String input) {
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return new DelimiterSpec(DEFAULT_DELIMITERS, input);
        }

        int customDelimCloserIndex = input.indexOf(CUSTOM_DELIMITER_CLOSER);
        CalculatorValidator.checkCustomDelimiterExists(customDelimCloserIndex);

        String delimiterPart = input.substring(CUSTOM_DELIMITER_PREFIX.length(), customDelimCloserIndex);
        CalculatorValidator.checkCustomDelimiterLengthIsOne(delimiterPart);

        char delimiter = delimiterPart.charAt(0);
        CalculatorValidator.checkCustomDelimiterIsNotDigit(delimiter);

        String regex = Pattern.quote(String.valueOf(delimiter));
        String numbers = input.substring(customDelimCloserIndex + CUSTOM_DELIMITER_CLOSER.length());

        return new DelimiterSpec(regex, numbers);
    }

    private record DelimiterSpec(String regex, String numbers) {}
}
