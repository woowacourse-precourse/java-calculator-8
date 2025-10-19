package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String DEFAULT_DELIMITER = "[,:]";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 기본 구분자를 통해서 문자열 분리
        String[] tokens = input.split(DEFAULT_DELIMITER);

        // 분리된 문자열 숫자로 변환
        int[] numbers = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            numbers[i] = Integer.parseInt(tokens[i]);
        }

        // 숫자들 더하기
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        System.out.println("결과: " + total);
    }
}
