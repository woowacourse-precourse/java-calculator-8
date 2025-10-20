package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("계산할 문자열 입력 : ");
        String input = Console.readLine();

        Validator.validateInput(input);

        String[] numbers = Parser.parseNumbers(input);

        Validator.validateNumber(numbers);

        int sum = Calculator.calculate(numbers);

        System.out.println("결과 : " + sum);
    }
}
