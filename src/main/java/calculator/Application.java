package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // 입력 메시지 및 입력줄 저장
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);
        System.out.println("결과 : " + result);
    }

    private static int calculate(String input) {
        // 빈 문자열 처리
        if (input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";  // 구분자
        String numbers = input;

        // 커스텀 구분자 추가
        if (input.startsWith("//")) {
            int delimiterEnd = input.indexOf("\n");
            String customDelimiter = input.substring(2, delimiterEnd);
            delimiter = "[,:" + customDelimiter + "]";  //  기본 구분자에 커스텀 구분자 추가
            numbers = input.substring(delimiterEnd + 1);    // '\n' 이후 문자열 파싱
        }

        String[] numberArray = numbers.split(delimiter);

        // 숫자 파싱 및 연산
        int sum = 0;
        for (String number : numberArray) {
            int num = Integer.parseInt(number);
            // 음수 예외 처리
            if (num < 0) {
                throw new IllegalArgumentException();
            }
            sum += num;
        }

        return sum;
    }
}