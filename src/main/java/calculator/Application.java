package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {

        // 기능 2: 기본 연산, 입력 문자열 처리
        StringCalculator calculator = new StringCalculator();
        // 기능 1: I/O
        // 1-1. 입력 안내
        System.out.println("덧셈할 문자열을 입력해주세요");
        // 1-2. 사용자 입력
        String input = Console.readLine();
        // 1-3. 연산 수행
        double result = calculator.add(input);
        // 1-4. 결과 출력
        System.out.println("결과 : " + result);

    }
}
