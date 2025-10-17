package calculator.util;

import java.util.Arrays;

public class InputParsingUtil {
    private final DelimiterUtil delimiterUtil;

    public InputParsingUtil(DelimiterUtil delimiterUtil) {
        this.delimiterUtil = delimiterUtil;
    }

    public Integer[] splitNumbers(String input) {
        String delimiterRegex = delimiterUtil.getInputDelimiterRegex(input);
        String registrationRemovedInput = delimiterUtil.getDelimiterRegistrationRemovedInput(input);

        if (registrationRemovedInput.isEmpty()) {
            Integer[] emptyInput = new Integer[1];
            emptyInput[0] = 0;
            return emptyInput;
        }

        String[] stringNumbers = Arrays.stream(registrationRemovedInput.split(delimiterRegex))
                .toArray(String[]::new);

        validateNumbers(stringNumbers);
        return Arrays.stream(stringNumbers).map(Integer::valueOf).toArray(Integer[]::new);
    }

    private void validateNumbers(String[] numbers) {
        for (String number : numbers) {
            char[] numberCharArray = number.toCharArray();
            if (numberCharArray.length == 0) {
                throw new IllegalArgumentException();
            } else {
                for (int i = 0; i < numberCharArray.length; i++) {
                    if (!Character.isDigit(numberCharArray[i])) {
                        throw new IllegalArgumentException();
                    }
                }
            }
        }
    }
}
