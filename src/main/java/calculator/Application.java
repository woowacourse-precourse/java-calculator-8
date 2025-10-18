package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        if(input == null || input.isEmpty()) {
            System.out.println("0");
            return;
        }

        String delimiter = "[,;]";

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n"); // \n 위치
            delimiter = input.substring(2, newlineIndex); // "//;\n" → ";"
            input = input.substring(newlineIndex + 1); // 숫자 부분
        }

        String[] tokens = input.split(delimiter);

        int sum = 0;
        for(String token: tokens) {
            if (token.isEmpty()) continue;
            sum += Integer.parseInt(token.trim());
        }

        System.out.println("결과: " + sum);
    }
}
