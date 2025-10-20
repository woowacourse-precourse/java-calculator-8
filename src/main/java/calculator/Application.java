package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import static java.lang.Integer.parseInt;

public class Application {
    public static void main(String[] args) {
        try {
            // 사용자에게 입력을 요청합니다.
            System.out.println("덧셈할 문자열을 입력해 주세요.");
            String input = Console.readLine();

            // 계산기 인스턴스 생성하고 덧셈을 수행합니다.
            StringCalculator calculator = new StringCalculator();
            int result = calculator.add(input);

            // 결과를 출력합니다.
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            // 요구사항에 따라 잘못된 값 입력 시 예외 메시지를 출력하고 애플리케이션을 종료합니다.
            System.err.println("[오류] " + e.getMessage());
        }
    }
}