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
            int delimiterEndIndex = input.indexOf("\n");
            if (delimiterEndIndex == -1) { // 실제 개행문자가 아니라 '\n' 문자일 때
                delimiterEndIndex = input.indexOf("\\n");
            }

            delimiter = input.substring(2, delimiterEndIndex);
            input = input.substring(delimiterEndIndex + (input.charAt(delimiterEndIndex) == '\\' ? 2 : 1));
        }

        String[] tokens = input.split(delimiter.equals("[,;]") ? delimiter : java.util.regex.Pattern.quote(delimiter));

        int sum = 0;
        for(String token: tokens) {
            if (token.isEmpty()) continue;
            int number = Integer.parseInt(token.trim());

            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }

            sum += number;
        }

        System.out.println("결과 : " + sum);
    }
}
