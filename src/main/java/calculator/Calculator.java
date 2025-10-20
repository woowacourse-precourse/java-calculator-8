package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {
    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputString = Console.readLine();

        Parser parser = new Parser();
        PositiveNumbers positiveNumbers = new PositiveNumbers(parser.parse(inputString));
        int sum = positiveNumbers.sum();

        System.out.println("결과 : " + sum);
    }
}