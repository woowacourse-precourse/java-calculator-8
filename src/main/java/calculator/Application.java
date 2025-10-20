package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    private static final String RESULT_PREFIX = "결과 : ";

    public static void main(String[] args) {
        StringAddCalculator calculator = new StringAddCalculator();

        System.out.println(INPUT_MESSAGE);
        String input = Console.readLine();
        int sum = calculator.add(input);
        System.out.println(RESULT_PREFIX + sum);
        Console.close();
    }
}
