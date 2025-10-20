package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        // 입력 안내 문구
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 계산 실행
        int result = StringCalculator.add(input);

        // 출력 형식
        System.out.println("결과 : " + result);
    }
}
