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
        if (input.startsWith("//")) {
            String delimter = input.substring(2, 3);
            String newInput = input.substring(5);
            numbers = newInput.split(delimter);
        } else {
            numbers = input.split(",|:");
        }
        return calculateSum(numbers);
    }

    public static int calculateSum(String[] numbers) {
        int sum = 0;
        for (String numberString : numbers) {
            try {
                int num = Integer.parseInt(numberString);
                sum += num;
                if (num < 0) {
                    throw new IllegalArgumentException("음수 계산 불가.");
                }
            }catch (NumberFormatException e) {
                throw new IllegalArgumentException("문자 계산 불가");
            }
        }
        return sum;
    }
}