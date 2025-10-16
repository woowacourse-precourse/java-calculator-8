package calculator;

public class DelimiterParser {

    private static final String DEFAULT_DELIMITERS_REGEX = ",:";

    public int[] splitNumbers(String input) {
        String customerDelimiter = extractCustomerDelimiter(input);

        if (customerDelimiter != null) {
            input = input.substring(5);
        }

        String regex = "[" + DEFAULT_DELIMITERS_REGEX + customerDelimiter + "]";
        String[] resultStr = input.split(regex);
        return convertToIntArray(resultStr);
    }

    private String extractCustomerDelimiter(String input) {
        if (input.startsWith("//")) {
            String substring = input.substring(3, 5);
            if (substring.equals("\\n")) {
                return input.substring(2, 3);
            }
        } else {
            return null;
        }

        throw new IllegalArgumentException("유효하지 않은 문자가 포함되어 있습니다.");
    }

    private int[] convertToIntArray(String[] input) {
        int[] result = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            String token = input[i];
            if (token == null || token.isEmpty() || !token.matches("^-?\\d+$")) {
                result[i] = 0;
            } else {
                result[i] = Integer.parseInt(token);
            }
        }

        return result;
    }
}
