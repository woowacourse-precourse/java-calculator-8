package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        System.out.println("결과 : " + calculate(input));
    }

    private static int calculate(String input) {
        int result=0;
        String delimiterPattern = "[,:]";

        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\\n");
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException();
            }
            delimiterPattern = Pattern.quote(input.substring(2, delimiterEndIndex));
            input = input.substring(delimiterEndIndex + 2);
        }

        if (!input.isEmpty()) {

            String[] numbers = input.split(delimiterPattern);
            for (String number : numbers) {
                try {
                    int num = Integer.parseInt(number);
                    if (num <= 0) {
                        throw new IllegalArgumentException();
                    }
                    result += num;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }
        }

        return result;
    }
}