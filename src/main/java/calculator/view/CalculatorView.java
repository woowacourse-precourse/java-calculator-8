package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class CalculatorView {

    /**
     * 사용자에게 안내 메시지를 출력하고 입력값을 읽어온다.
     *
     * @return 콘솔에서 입력받은 문자열
     */
    public static String readInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }

    /**
     * 계산 결과를 정수 또는 실수 형태로 출력한다.
     *
     * @param result 출력할 계산 결과
     */
    public static void displayResult(Double result) {
        if (result - result.intValue() == 0) {
            System.out.println("결과 : " + result.intValue());
            return;
        }
        System.out.println("결과 : " + result);
    }
}
