package calculator;

import calculator.util.CalculatorUtil;
import calculator.util.DelimiterUtil;
import calculator.util.InputParsingUtil;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        DelimiterUtil delimiterUtil = new DelimiterUtil();
        InputParsingUtil inputParser = new InputParsingUtil(delimiterUtil);
        CalculatorUtil calculatorUtil = new CalculatorUtil();

        Integer[] numbers = inputParser.splitNumbers(input);
        int sum = calculatorUtil.sum(numbers);
        System.out.println("결과 : " + sum);
    }
}
