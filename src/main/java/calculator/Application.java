package calculator;
import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);
        System.out.println("결과 : " + result);
    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";
        String numbers = input;

        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n");
            String customDelimiter = input.substring(2, newlineIndex);
            delimiter = Pattern.quote(customDelimiter);
            numbers = input.substring(newlineIndex + 1);
        }

        return sum(numbers.split(delimiter));
    }

    private static int sum(String[] tokens) {
        int total = 0;
        for (String token : tokens) {
            int number = Integer.parseInt(token);
            if (number < 0) {
                throw new IllegalArgumentException();
            }
            total += number;
        }
        return total;
    }
}