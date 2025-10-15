package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int sum = StringCalculator.add(input); // 예외 발생 시 그대로 던져 종료
        System.out.println("결과 : " + sum);
    }
}
