package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = add(input);
        System.out.println("결과 : " + result);
    }

    private static int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return sumNumbers(splitNumbers(text));
    }

    private static String[] splitNumbers(String text) {
        return text.split("[,:]");
    }

    private static int sumNumbers(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}