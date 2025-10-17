package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result;
        String[] numbers;

        if (input.isEmpty()) {
            result = 0;
            System.out.println("결과 : " + result);
            return;
        } else if (input.startsWith("//")) {
            String delimter = input.substring(2, 3);
            String newInput = input.substring(5);
            numbers = newInput.split(delimter);
            calculateSum(numbers);
        } else {
            numbers = input.split(",|:");
            calculateSum(numbers);
        }
    }

    public static void calculateSum(String[] numbers) {
        int sum = 0;
        for (String numberString : numbers) {
            try {
                sum += Integer.parseInt(numberString);
                if (Integer.parseInt(numberString) < 0) {
                    throw new IllegalArgumentException();
                }
            }catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }
        System.out.println("결과 : " + sum);
    }
}