package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String[] devide = input.split("[,:]+");
        Pattern pattern = Pattern.compile("//.*\n");
        Matcher matcher = pattern.matcher(input);

        int sum = 0;
        for (String num : devide) {
            sum += Integer.parseInt(num);
        }

        System.out.println(sum);
    }
}
