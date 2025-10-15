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
            throw e;  // 예외 발생 시 애플리케이션 종료
        }
    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbersString = input;

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {

            String processedInput = input.replace("\\n", "\n");

            int delimiterEndIndex = processedInput.indexOf("\n");
            if (delimiterEndIndex != -1) {
                String customDelimiter = processedInput.substring(2, delimiterEndIndex);
                delimiter = "[,:" + java.util.regex.Pattern.quote(customDelimiter) + "]";
                numbersString = processedInput.substring(delimiterEndIndex + 1);
            }
        }

        String[] numbers = numbersString.split(delimiter);
        return sumNumbers(numbers);
    }

    private static int sumNumbers(String[] numbers) {
        int sum = 0;
        for (String number : numbers) {
            sum += parseNumber(number);
        }
        return sum;
    }

    private static int parseNumber(String number) {
        try {
            int num = Integer.parseInt(number.trim());
            if (num < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + number);
        }
    }
}