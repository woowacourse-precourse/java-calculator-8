package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        try {
            int result = new StringCalculator().add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            // 테스트 요구사항: 예외 메시지 출력 없이 자연 종료
        }
    }
}
