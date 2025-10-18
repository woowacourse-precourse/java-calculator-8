package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.math.BigInteger;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        Calculator calculator = new Calculator();

        calculator.setCalculatorChars('0', '1', '2', '3', '4', '5', '6', '7', '8', '9');
        calculator.setDefaultDelimiters(',', ':');
        calculator.setCustomDelimiterPattern("//", "\\n");

        String input = Console.readLine();

        BigInteger result = calculator.run(input);

        System.out.println("결과 : " + result);
    }
}
