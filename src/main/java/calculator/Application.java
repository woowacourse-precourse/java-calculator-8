package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // 1. 입력
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 2. 입력값 처리
        String regexPattern = "^//(\\D)\\\\n";
        String separator = "[,:";

        Matcher matcher = Pattern.compile(regexPattern).matcher(input);
        String numbersString = input;
        if (matcher.find()) {
            separator += matcher.group(1);
            numbersString = input.substring(matcher.end());
        }
        separator += "]";
        String[] numbers = numbersString.split(separator);

        // 3. 연산
        int sum = 0;
        for (String number : numbers) {
            if (number.isEmpty()) {
                continue;
            }
            try {
                int num = Integer.parseInt(number);
                if (num <= 0) {
                    throw new IllegalArgumentException();
                }
                sum += num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }

        // 4. 출력
        System.out.println("결과 : " + sum);
    }

}
