package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해주세요.");
        String str = Console.readLine();

        int sum = 0;
        if (str == null || str.isBlank()) {
            sum = 0;
            System.out.println("결과 : " + sum);
            return;
        }

        int num = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                num = str.charAt(i) - '0';
            }
            if (str.charAt(i) == ',' || str.charAt(i) == ':') {
                sum += num;
            }
        }
        if (str.charAt(str.length() - 1) >= 0 && str.charAt(str.length() - 1) <= '9') {
            sum += str.charAt(str.length() - 1) - '0';
        }
        System.out.println("결과 : " + sum);
    }
}
