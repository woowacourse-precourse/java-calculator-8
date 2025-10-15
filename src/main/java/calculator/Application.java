package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 디버깅: 입력값 확인
        System.out.println("[DEBUG] 입력값: " + input);
        System.out.println("[DEBUG] 길이: " + input.length());
        for (int i = 0; i < input.length(); i++) {
            System.out.println(
                    "[DEBUG] [" + i + "] = '" + input.charAt(i) + "' (ASCII: " + (int) input.charAt(i) + ")");
        }

        int result = StringAddCalculator.add(input);
        System.out.println("결과 : " + result);
    }
}
