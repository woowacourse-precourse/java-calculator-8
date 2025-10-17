package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {

    static final String pattern = "^\\d+([,:]\\d+)*$";
    static final String customPattern = "^//(.)\\\\n\\d+(\\1\\d+)*$";
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        if (input.startsWith("//")) {
            System.out.println(Pattern.matches(customPattern, input));
            return;
        }

        boolean matches = Pattern.matches(pattern, input);
        System.out.println(matches);
        return;

    }
}
