package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);

        System.out.println("결과 : " + result);
    }

    public static int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        String[] numbers;
        numbers = parseNumbers(input);

        return calculateSum(numbers);
    }

    private static String[] parseNumbers(String input) {
        if (input.startsWith("//")) {
            return parseCustomDelimiter(input);
        } else {
            return input.split(",|:");
        }
    }

    private static String[] parseCustomDelimiter(String input) {

        int delimiterEndIndex = input.indexOf("\\n");

        String delimiter = input.substring(2, delimiterEndIndex);
        String newInput = input.substring(delimiterEndIndex + 2);

        return newInput.split(delimiter);
    }

    public static int calculateSum(String[] numbers) {
        int sum = 0;
        for (String numberString : numbers) {
            try {
                int num = Integer.parseInt(numberString);
                if (num < 0) {
                    throw new IllegalArgumentException("음수는 계산 불가합니다.");
                }
                sum += num;
            }catch (NumberFormatException e) {
                throw new IllegalArgumentException("문자는 계산 불가합니다.");
            }
        }
        return sum;
    }
}