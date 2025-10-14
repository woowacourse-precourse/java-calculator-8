package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {

    private static long stringAdditionCalculator(String input) {
        long result = 0L;
        return result;
    }

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.\n");
        String input = Console.readLine();
        long result = stringAdditionCalculator(input);
        System.out.println("결과 : "+result);
        Console.close();
    }
}
