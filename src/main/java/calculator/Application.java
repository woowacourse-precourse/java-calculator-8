package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        if(input == null || input.isEmpty()) {
            System.out.println("0");
            return;
        }

        String[] tokens = input.split(",;");

        int sum = 0;
        for(String token: tokens) {
            sum += Integer.parseInt(token);
        }

        System.out.println("결과: " + sum);
    }
}
