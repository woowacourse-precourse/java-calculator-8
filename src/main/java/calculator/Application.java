package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(str);
        String[] nums;
        int ans = 0;
        if (matcher.find()) {
            String delim = matcher.group(1);
            nums = matcher.group(2).split(delim);
        } else {
            nums = str.split("[,:]");
        }

        for (String num : nums) {
            ans += toPos(num);
        }

        System.out.println("결과 : " + ans);
    }

    private static int toPos(String str) {
        if (str.isBlank()) {
            return 0;
        }

        int pos = Integer.parseInt(str);
        if (pos <= 0) {
            throw new IllegalArgumentException();
        }
        return pos;
    }
}
