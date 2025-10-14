package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();

        int n = input.length();

        boolean isInputValid = true;
        int num = 0;
        int result = 0;
        Set<Character> sep = Set.of(',', ':');


        for (int i = 0; i < n; ++i) {
            char c = input.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + Character.getNumericValue(c);
            } else if (sep.contains(c)) {
                result += num;
                num = 0;
            }
        }

        result+=num;

        System.out.println("결과 : " + result);
    }
}
