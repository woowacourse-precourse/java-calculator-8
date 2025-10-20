package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        try {
            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    public static int calculate(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        return sumNumbers(text, "");
    }

    private static int sumNumbers(String numbersText, String customDelimiters) {
        String normalizedText = numbersText.replace(':', ',');

        String[] numberTokens = normalizedText.split(",");
        int sum = 0;

        for (String token : numberTokens) {
            String trimmedToken = token.trim();
            if (trimmedToken.isEmpty()) {
                continue;
            }

            int number;
            try {
                number = Integer.parseInt(trimmedToken);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("입력값에 숫자가 아닌 문자가 포함되어 있습니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("입력값에 음수는 허용되지 않습니다.");
            }

            sum += number;
        }

        return sum;
    }
}

