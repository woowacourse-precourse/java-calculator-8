package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine();

        StringParser parser = new StringParser();
        List<Integer> numbers = parser.parse(input);

        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }


        Calculator calculator = new Calculator();
        int result = calculator.sum(numbers);

        System.out.println("결과 : " + result);
    }
}
