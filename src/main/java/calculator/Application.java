package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result;
        String[] numbers;
        int sum = 0;

        if (input.isEmpty()) {
            result = 0;
            System.out.println("결과 : " + result);
            return;

        } else {
            numbers = input.split(",");

            for (int i = 0; i < numbers.length; i++) {
                sum += Integer.parseInt(numbers[i]);
            }

            System.out.println("결과 : " + sum);
        }
    }
}