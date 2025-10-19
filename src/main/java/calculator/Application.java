package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.print("문자열 입력: ");
        String input = Console.readLine();

        int result = StringCalculator.add(input);
        System.out.println("결과 : " + result);


    }
}
