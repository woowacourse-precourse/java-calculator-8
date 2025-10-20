package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 빈 문자열 처리
        if (input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String[] numbers;

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");
            int delimiterEndIndex = input.indexOf("\n");
            if (delimiterEndIndex == -1) {
                throw new IllegalArgumentException();
            }
            String customDelimiter = input.substring(2, delimiterEndIndex);
            String numberPart = input.substring(delimiterEndIndex + 1);
            numbers = numberPart.split("[" + customDelimiter + "]");
        } else {
            numbers = input.split("[,:]");
        }

        // 숫자 변환 및 합계 계산
        int sum = 0;
        for (String number : numbers) {
            String trimmed = number.trim();
            // 테스트 과정에서 빈 값이 들어간 상태에서도 정상 작동되는 이슈 발견
            // fix: 빈 값이면 예외 발생
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException();
            }

            try {
                int num = Integer.parseInt(trimmed);
                if (num < 0) {
                    throw new IllegalArgumentException();
                }
                sum += num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException();
            }
        }

        System.out.println("결과 : " + sum);
    }
}