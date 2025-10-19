package calculator;

import camp.nextstep.edu.missionutils.Console;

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
        // TODO: 숫자 덧셈 로직 구현
        return 0;
    }
}