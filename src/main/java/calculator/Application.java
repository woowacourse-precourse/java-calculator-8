package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        String[] numbers = str.split(",|:");
        int ans = 0;
        for (String num : numbers) {
            ans += Integer.parseInt(num);
        }

        System.out.println("결과 : " + ans);
    }
}
