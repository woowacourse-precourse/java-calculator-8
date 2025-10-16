package calculator;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = scanner.nextLine();
        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }
        String num[];
        if (input.contains("//")){
            int index = input.indexOf("\\n");
            String custom = input.substring(2, index);
            String numbers = input.substring(index + 2);
            num = numbers.split(Pattern.quote(custom) + "|,|;");
        }
        else {
            num = input.split(",|;");
        }

        return;
    }
}