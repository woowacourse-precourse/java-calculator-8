package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // "\n"을 타이핑한 경우 실제 개행으로 치환
        if (input != null && input.contains("\\n")) {
            input = input.replace("\\n", "\n");
        }

        int sum = splitAndSum(input);
        System.out.println("결과 : " + sum);
    }

    public static int splitAndSum(String input){
        return StringCalculator.splitAndSum(input);
    }
}
