package calculator.util;

public class InputParsingUtil {
    private final DelimiterUtil delimiterUtil;

    public InputParsingUtil(DelimiterUtil delimiterUtil) {
        this.delimiterUtil = delimiterUtil;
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
