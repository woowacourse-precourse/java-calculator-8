package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 예: "1,2" => 3, "1,2,3" => 6, "1,2:3" => 6
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String[] numbers = input.split("[,:]");
        long sum = 0;
        for (String n : numbers) {
            if (n != null && n.isEmpty()) {
                continue;
            }
            sum += Integer.valueOf(n);
        }

        System.out.println("결과 : " + sum);
    }
}
