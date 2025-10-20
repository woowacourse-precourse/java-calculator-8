package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 계산기 인스턴스
        StringCalculator calculator = new StringCalculator();

        try {
            System.out.println("덧셈할 문자열을 입력해 주세요.");
            String input = Console.readLine();

            int answer = calculator.add(input);

            System.out.println("결과 : " + answer);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
