package calculator;


import calculator.operation.Calculator;
import calculator.parser.InputParser;
import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("계산식을 입력해주세요.\n");

        String expression = Console.readLine();
        InputParser inputParser = new InputParser(",:", "//", "\\n");
        List<Integer> numbers = inputParser.parse(expression);
        int sum = Calculator.sum(numbers);
        System.out.println("결과 : " + sum);

        Console.close();
    }
}
