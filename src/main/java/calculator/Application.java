package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * 프로그램의 진입점 (Main 클래스)
 * 사용자의 입력을 받아 문자열 덧셈 결과를 출력하는 기능을 담당한다.
 */
public class Application {

    /**
     * 프로그램 실행 진입 메서드
     * <p>
     * - 사용자에게 문자열 입력을 요청하고 <br>
     * - {@link StringCalculator#calculate(String)} 메서드를 호출하여 결과를 계산한 후 <br>
     * - 결과를 출력한다.
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 사용자 입력 받기
        String input = Console.readLine();

        // 입력 문자열을 계산기로 전달하여 합산 결과를 받음
        int result = StringCalculator.calculate(input);

        // 계산 결과 출력
        System.out.println("결과 : " + result);
    }
}