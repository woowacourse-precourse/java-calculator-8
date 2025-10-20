package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {

    public static int adder(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";


        String[] numbers = input.split(delimiter);
        int sum = 0;

        for (String numStr : numbers) {
            if (!numStr.trim().isEmpty()) {
                int number = Integer.parseInt(numStr.trim());
                sum += number;
            }
        }

        return sum;
    }


    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        System.out.println("결과 : " + adder(input));
    }
}