package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        String input = Console.readLine();

        validateInput(input);
        String[] tokens = getTokens(input);
        int[] numbers = getNumbers(tokens);

        System.out.println("결과 : " + calculateSum(numbers));
    }

    private static void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어있습니다.");
        }
    }

    private static void validateNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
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

    private static int[] getNumbers(String[] tokens) {
        int[] numbers = new int[tokens.length];

        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = parseTokenToNumber(tokens[i]);
        }

        return numbers;
    }

    private static int parseTokenToNumber(String token) {
        final int number;

        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식이 잘못되었습니다.");
        }

        validateNumber(number);

        return number;
    }

    private static int calculateSum(int[] numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}
