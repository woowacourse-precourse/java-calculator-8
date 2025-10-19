package calculator;

import camp.nextstep.edu.missionutils.Console;

public class StringCalculator {

    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);
        System.out.println("결과: " + result);
    }

    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 기본 구분자 처리
        String[] numbers = splitByDefaultDelimiters(input);
        return sumNumbers(numbers);
    }

    private String[] splitByDefaultDelimiters(String input) {
        return input.split("[,:]");
    }

    private int sumNumbers(String[] numbers) {
        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                sum += Integer.parseInt(number.trim());
            }
        }
        return sum;
    }
}
