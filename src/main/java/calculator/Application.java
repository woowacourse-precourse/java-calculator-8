package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 빈 문자열 처리 과정
        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }
        System.out.println("결과 : 0");
    }
}
