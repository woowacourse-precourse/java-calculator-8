package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String[] tokens = split(input);

        int result = 0;


        System.out.println("결과 : " + result);
    }

    private static String[] split(String input) {
        // 커스텀 구분자 패턴인지 확인
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n");

            String customDelimiter = input.substring(2, newlineIndex);
            String numbersPart = input.substring(newlineIndex + 1);
            return numbersPart.split(customDelimiter);
        }

        // 기본 구분자(, :)
        return input.split(",|:");
    }
}
