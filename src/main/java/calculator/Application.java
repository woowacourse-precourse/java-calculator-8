//// https://github.com/woowacourse-precourse/java-calculator-8/pull/126
//
package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = Console.readLine();

        try {
            StringCalculator calculator = new StringCalculator();
            int result = calculator.add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("잘못된 입력입니다: " + e.getMessage());
        }
    }
}

class StringCalculator {
    int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        text = text.replace("\\n", "\n");

        String[] numbers;

        if (text.startsWith("//")) {
            int newLineIndex = text.indexOf('\n');
            if (newLineIndex == -1) {
                throw new IllegalArgumentException("Custom separator format is invalid.");
            }

            String customSeparator = text.substring(2, newLineIndex);
            String numberString = text.substring(newLineIndex + 1);
            numbers = numberString.split(Pattern.quote(customSeparator));
        } else {
            numbers = text.replace(':', ',').split(",");
        }

        int sum = 0;
        for (String s : numbers) {
            if (s.isEmpty()) continue;

            int number;
            try {
                number = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력 가능합니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }

            sum += number;
        }
        return sum;
    }
}



