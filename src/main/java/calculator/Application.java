package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 1) 안내 문구 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 2) 사용자 입력 받기
        String input = Console.readLine();

        // 3) 빈 입력 처리
        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        // 4) 입력값 출력 (확인용)
        System.out.println(input);
    }
}
