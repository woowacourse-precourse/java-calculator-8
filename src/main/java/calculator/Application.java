package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine();

        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String delimiter = "[,:]"; 
        String numbers = input;

        // 커스텀 구분자 확인
        if (input.startsWith("//")) {
            int delimiterEnd = input.indexOf("\\n");
            if (delimiterEnd == -1) {
                throw new IllegalArgumentException("잘못된 형식입니다.");
            }
            String customDelimiter = input.substring(2, delimiterEnd);
            numbers = input.substring(delimiterEnd + 2);
            String escapedDelimiter = java.util.regex.Pattern.quote(customDelimiter);
            delimiter = escapedDelimiter + "|,|:";
        }

        String[] numberArray = numbers.split(delimiter);

        int sum = 0;
        for (String num : numberArray) {
            sum += Integer.parseInt(num);
        }

        System.out.println("결과 : " + sum);
    }
}
