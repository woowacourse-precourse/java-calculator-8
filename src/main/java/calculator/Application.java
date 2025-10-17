package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {

    static final String pattern = "^\\d+([,:]\\d+)*$";
    static final String customPattern = "^//(.)\\\\n\\d+(\\1\\d+)*$";
    static String delimiter = null;

    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        if (input.startsWith("//")) {
            boolean matches = Pattern.matches(customPattern, input);
            if (!matches) throw new IllegalArgumentException("입력 형식 오류입니다.");

            delimiter = input.substring(2, 3);
            System.out.println(delimiter);

            String numPart = input.substring(5);
            System.out.println(numPart);

            String[] split = numPart.split(Pattern.quote(delimiter));

            int sum = 0;
            for (String s : split) {
                sum += Integer.parseInt(s);
            }

            System.out.println(sum);
            return ;

        }

        boolean matches = Pattern.matches(pattern, input);

        if (!matches) throw new IllegalArgumentException("입력 형식 오류입니다.");


        delimiter = input.substring(2, 3);

        String[] numbers = input.split("[,:]");
        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        System.out.println(sum);

    }
}
