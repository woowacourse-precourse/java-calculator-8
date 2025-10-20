package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.awt.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static String DEFAULT_DELIMITERS = ",|:";

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);
        System.out.println("결과 : " + result);
    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()){
            return 0;
        }

        String[] numbers = Delimiter(input);
        return sum(numbers);
    }

    private static String[] Delimiter(String input) {

        Matcher matcher = Pattern.compile("//(.*)\n(.*)").matcher(input);
        if (matcher.matches()) {
            String customDel = Pattern.quote(matcher.group(1));
            String numbers = matcher.group(2);

            return numbers.split(customDel);
        }
        return input.split(DEFAULT_DELIMITERS);
    }

    private static int sum(String[] numbers){
        int total = 0;

        for (String num : numbers) {
            total += PositiveNumber(num);
        }

        return total;
    }
}
