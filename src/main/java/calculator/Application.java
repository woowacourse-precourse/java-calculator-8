package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = inputValidation(input);
        System.out.println("결과 : " + result);
    }

    private static int inputValidation(String input) {
        if (input.contains(",") || input.contains(":")) {
            String[] numbers = input.split("[,|:]");

            return total(numbers);

        } else if (input.matches("//.+\\\\n.+")) {
            int beginIndex = input.indexOf("//");
            int endIndex = input.indexOf("\\n");
            String identifier = input.substring(beginIndex + 2, endIndex);

            String separations = input.substring(endIndex + 2);
            String[] numbers = separations.split(identifier);

            return total(numbers);
        }
        return 0;
    }

    private static int total(String[] numbers) {
        int sum = 0;

        for (String number : numbers) {
            if (number.matches("-\\d+|.*\\D.*")) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }

            sum += Integer.parseInt(number);
        }

        return sum;
    }
}
