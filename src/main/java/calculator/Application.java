package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * 애플리케이션 실행 진입점 클래스
 * 사용자로부터 문자열 입력을 받고 계산기를 통해 결과를 출력
 */
public class Application {
    public static void main(String[] args) {
        // 사용자에게 입력 안내 메시지 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // Console.readLine()으로 사용자 입력 받기
        String input = Console.readLine();

        try {
            // 입력 문자열을 계산기에 전달하고 결과 반환
            int result = Calculator.calculate(input);

            // 결과 출력
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            // 테스트 기준에 따라 예외 발생 시 그대로 던짐
            throw e;
        }
    }
}
