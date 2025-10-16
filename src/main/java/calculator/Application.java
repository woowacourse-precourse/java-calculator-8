package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        final Calculator calculator = new Calculator();
        // 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        final String input = Console.readLine();
        //덧셈 계산기 작동
        try {
            Long ans = calculator.add(input);
            System.out.println("결과 : " + ans);
        } catch (IllegalArgumentException ignored) {
        }
    }
}
