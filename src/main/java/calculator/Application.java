package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        try {
            String input = Console.readLine();
            input = input.replace("\\n", "\n");

            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("에러 : " + e.getMessage());
            System.exit(1);
        }
    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiterRegex = ",|:";
        String processedInput = input;

        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\n");
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException(
                        "커스텀 구분자 형식이 잘못되었습니다."
                );
            }

            String customDelimiter = input.substring(2, delimiterEndIndex);
            processedInput = input.substring(delimiterEndIndex + 1);

            customDelimiter = java.util.regex.Pattern.quote(customDelimiter);
            delimiterRegex = "," + "|" + ":" + "|" + customDelimiter;
        }

        String[] numbers = processedInput.split(delimiterRegex);
        int sum = 0;

        for (String number : numbers) {
            try {
                int n = Integer.parseInt(number);
                if (n < 0) {
                    throw new IllegalArgumentException(
                            "음수는 허용되지 않습니다: " + n
                    );
                }
                sum += n;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "숫자가 아닌 값이 포함되어 있습니다: " + number
                );
            }
        }

        return sum;
    }
}
