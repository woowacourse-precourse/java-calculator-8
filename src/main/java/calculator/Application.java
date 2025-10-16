package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.print("Please enter the string to add : ");
        String input = Console.readLine();
        int result;
        try {
            result = calculate(input);
        } catch (IllegalArgumentException e) {
            throw e;
        }
        System.out.println("Result : " + result);
    }

    public static int calculate(String str) throws IllegalArgumentException {
        if (str == "") {
            return 0;
        } else {
            Pattern pattern = Pattern.compile("//(.+?)\\\\n(.*)");
            Matcher matcher = pattern.matcher(str);

            if (matcher.find()) {
                String delimiter = matcher.group(1);

                String numsString = str.substring(4 + delimiter.length());
                String[] nums = numsString.split(delimiter);
                int total = 0;
                for (String num : nums) {
                    if (Integer.parseInt(num) <= 0) {
                        throw new IllegalArgumentException();
                    }
                    total += Integer.parseInt(num);
                }
                return total;
            } else {
                String[] nums = str.split(",|:");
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
    }
}
