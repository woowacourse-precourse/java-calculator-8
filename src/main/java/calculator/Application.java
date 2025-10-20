package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력하세요.");

        String input = Console.readLine();  // 입력 받기
        int result = Calculator.add(input); // 계산 수행

        System.out.println("결과 : " + result);


    }
}
