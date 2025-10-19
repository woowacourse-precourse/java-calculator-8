package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine().trim();

        int result = 0;

        if (!input.isBlank()) {
            result = Integer.parseInt(input);
        }

        System.out.printf("결과 : %d", result);
    }
}
