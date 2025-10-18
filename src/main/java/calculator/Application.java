package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String reg = "[,:]";
        String text = input;

        Pattern pattern = Pattern.compile("//(.*)\\\\n(.*)");
        Matcher matcher = pattern.matcher(input);

        if (matcher.matches()) {
            String custom = matcher.group(1);
            text = matcher.group(2);

            reg += "|" + Pattern.quote(custom);
        }

        String[] devide = text.split(reg);

        int sum = 0;
        for (String num : devide) {
            if (!num.trim().isEmpty()) {
                sum += Integer.parseInt(num);
            }
        }

        System.out.println("결과 : " + sum);
    }
}
