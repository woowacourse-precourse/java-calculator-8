package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String customSeparator = "";
        String expression = input;
        if (input.startsWith("//")) {
            Pattern pattern = Pattern.compile("//(.)\\\\n(.*)");
            Matcher matcher = pattern.matcher(input);

            if (matcher.find()) {
                customSeparator = matcher.group(1);
                expression = matcher.group(2);
            }
        }

        String[] separator = { ",", ":", customSeparator };
        String[] numbers = expression.split(String.join("|", separator));

        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                sum += Integer.parseInt(number.trim());
            }
        }

        System.out.println("결과 : " + sum);
    }
}
