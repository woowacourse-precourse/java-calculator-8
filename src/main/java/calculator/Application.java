package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import static java.lang.Integer.parseInt;

public class Application {
    public static void main(String[] args) {
        // 사용자에게 입력을 요청합니다.
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input;
        try {
            input = Console.readLine();
        } catch (Exception e) {
            // 빈 입력이나 예외 발생 시 빈 문자열로 처리
            input = "";
        }

        // 계산기 인스턴스 생성하고 덧셈을 수행합니다.
        StringCalculator calculator = new StringCalculator();
        int result = calculator.add(input);

        // 결과를 출력합니다.
        System.out.println("결과 : " + result);
    }
}