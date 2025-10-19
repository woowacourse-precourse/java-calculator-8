package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        int sum = Calculator.add(InputParser.parseToInt(input));
        System.out.println("결과 : " + sum);
        Console.close();
    }
}
