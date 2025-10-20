package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = add(input);
        System.out.println("결과 : " + result);
    }

    private static int add(String input) {
        if (input == null || input.isBlank()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = input.replace("\\n", "\n");

        if (numbers.startsWith("//")) {
            int newlineIndex = numbers.indexOf('\n');
            String custom = numbers.substring(2, newlineIndex);
            delimiter += "|" + Pattern.quote(custom);
            numbers = numbers.substring(newlineIndex + 1);
        }

        String[] tokens = numbers.split(delimiter, -1);
        int sum = 0;
        for (String token : tokens) {
            if (token.isBlank() || !token.matches("\\d+")) {
                throw new IllegalArgumentException("잘못된 입력 값입니다.");
            }
            int n = Integer.parseInt(token);
            if (n < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }
            sum += n;
        }
        return sum;
    }
}
