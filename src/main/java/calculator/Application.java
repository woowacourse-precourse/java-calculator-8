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
            // \\n을 실제 개행문자로 변환
            input = input.replace("\\n", "\n");
            int delimiterEndIndex = input.indexOf("\n");
            String customDelimiter = input.substring(2, delimiterEndIndex);
            String numberPart = input.substring(delimiterEndIndex + 1);
            numbers = numberPart.split("[" + customDelimiter + "]");
        } else {
            // 기본 구분자(쉼표, 콜론)로 분리
            numbers = input.split("[,:]");
        }

        // 모든 숫자의 합 계산
        int sum = 0;
        for (String number : numbers) {
            if (!number.trim().isEmpty()) {
                sum += Integer.parseInt(number.trim());
            }
        }

        System.out.println("결과 : " + sum);
    }
}