package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {
    public void run() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputString = Console.readLine();

        if (inputString == null) {
            throw new IllegalArgumentException("입력값은 null이 될 수 없습니다.");
        }
        if (inputString.trim().isEmpty()) {
            throw new IllegalArgumentException("입력값은 빈 문자열이 될 수 없습니다.");
        }

        Parser parser = new Parser();
        PositiveNumbers positiveNumbers = new PositiveNumbers(parser.parse(inputString));
        int sum = positiveNumbers.sum();

        System.out.println("결과 : " + sum);
    }
}