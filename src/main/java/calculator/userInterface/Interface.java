package calculator.userInterface;

import camp.nextstep.edu.missionutils.Console;

public class Interface {

    public static String input() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if (input.isEmpty()) {
            return "0";
        }
        return input;
    }

    public static void output(int sum) {
        System.out.println("결과 : " + sum);
    }
}
