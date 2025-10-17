package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        String input = Console.readLine();

        validateInput(input);
        String[] tokens = getTokens(input);
    }

    private static void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }
    }

    public static String[] getTokens(String input) {
        String delimiter = ",|:";
        String customDelimiterPrefix = "//";
        String customDelimiterSuffix = "\\n";

        if (input.startsWith(customDelimiterPrefix)) {
            int idx = input.indexOf(customDelimiterSuffix);
            delimiter = input.substring(customDelimiterPrefix.length(), idx);
            input = input.substring(idx + customDelimiterSuffix.length());
        }

        return input.split(delimiter);
    }
}
