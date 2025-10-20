package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine();

        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String delimiter = "[,:]";

        String[] numberArray = input.split(delimiter);

        int sum = 0;
        for (String num : numberArray) {
            sum += Integer.parseInt(num);
        }

        System.out.println("결과 : " + sum);
    }
}
