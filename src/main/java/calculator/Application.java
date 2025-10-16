package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result;

        if (input.isEmpty()) {
            result = 0;
        } else {
            result = Integer.parseInt(input);
        }

        System.out.println("결과 : " + result);
    }
}
