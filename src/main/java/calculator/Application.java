package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = add(input);
        System.out.println("결과 : " + result);
    }

    private static int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return sumNumbers(splitNumbers(text));
    }

    private static String[] splitNumbers(String text) {
        Matcher matcher = Pattern.compile("//(.*)(?:\\\\n|\n)(.*)").matcher(text);
        if (matcher.matches()) {
            String delimiter = matcher.group(1);
            String numbersText = matcher.group(2);

            if (numbersText.isEmpty()) {
                return new String[0];
            }
            return numbersText.split(Pattern.quote(delimiter));
        }
        return text.split("[,:]");
    }

    private static int sumNumbers(String[] numbers) {
        return Arrays.stream(numbers)
                .mapToInt(Integer::parseInt)
                .sum();
    }
}