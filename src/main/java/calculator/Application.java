package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    public static int adder(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";
        String numbersText = input;


        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(input);
        if (matcher.find()) {
            delimiter = Pattern.quote(matcher.group(1));
            numbersText = matcher.group(2);
        }

        String[] numbers = numbersText.split(delimiter);
        int sum = 0;
        try {
            for (String numStr : numbers) {
                if (!numStr.trim().isEmpty()) {
                    int number = Integer.parseInt(numStr.trim());
                    if (number < 0) {
                        throw new IllegalArgumentException("입력값에 음수가 포함될 수 없습니다.");
                    }
                    sum += number;
                }
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.", e);
        }
        return sum;
    }


    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        System.out.println("결과 : " + adder(input));
    }
}