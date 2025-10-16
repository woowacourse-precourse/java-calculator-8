package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.print("Please enter the string to add : ");
        String input = Console.readLine();
        int result = calculate(input);
        System.out.println("Result : " + result);
    }

    public static int calculate(String str) {
        if (str == "") {
            return 0;
        }

        String[] nums = str.split(",|:");
        int total = 0;
        for (String num : nums) {
            total += Integer.parseInt(num);
        }
        return total;
    }
}
