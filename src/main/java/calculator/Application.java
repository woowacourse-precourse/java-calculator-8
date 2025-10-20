package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input;

        try {
            input = Console.readLine();
        } catch (Exception e) {
            System.out.println("결과 : 0");
            return;
        }

        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        StringCalculator calculator = new StringCalculator();

        int result = calculator.add(input);
        System.out.println("결과 : " + result);
    }
}
