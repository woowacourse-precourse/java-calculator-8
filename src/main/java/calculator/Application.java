package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result;
        try {
            result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("오류 발생 : " + e);
            throw e;
        }
    }

    public static int calculate(String str) throws IllegalArgumentException {
        if (str.isEmpty()) {
            return 0;
        } else {
            Pattern pattern = Pattern.compile("//(.+?)\\\\n(.*)");
            Matcher matcher = pattern.matcher(str);

            if (matcher.find()) {
                String delimiter = matcher.group(1);
                String numsString = matcher.group(2);
                String[] nums = numsString.split(Pattern.quote(delimiter));
                return add(nums);
            } else {
                String[] nums = str.split(",|:");
                return add(nums);
            }
        }
    }

    public static int add(String[] nums) {
        int total = 0;
        for (String num : nums) {
            if (Integer.parseInt(num) <= 0) {
                throw new IllegalArgumentException();
            }
            total += Integer.parseInt(num);
        }
        return total;
    }
}
