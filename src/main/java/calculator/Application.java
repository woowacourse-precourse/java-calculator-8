package calculator;

import calculator.util.DefaultDelimiterConstant;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 입력 받기 및 앞뒤 공백 제거
        String input = Console.readLine().trim();

        // result 변수 선언 및 0으로 초기화
        int result = 0;

        // 입력이 빈 문자열이 아닌 경우
        if (!input.isBlank()) {
            // 기본 구분자(콤마, 콜론)로 문자열 분리
            String[] numbers = input.split(DefaultDelimiterConstant.DEFAULT_DELIMITERS);

            // 각 숫자를 정수로 변환하여 result에 sum
            for (String number : numbers) {
                int parsed = Integer.parseInt(number);
                result += parsed;
            }
        }

        System.out.printf("결과 : %d", result);
    }
}
