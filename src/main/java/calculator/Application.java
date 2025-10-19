package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        StringAddCalculator calculator = new StringAddCalculator();
        String input = Console.readLine();

        int result = calculator.add(input);
        System.out.println("결과 : " + result);
        Console.close();
    }
}
