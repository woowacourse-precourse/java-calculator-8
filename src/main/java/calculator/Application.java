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

        // 쉼표 또는 콜론으로 분리
        String[] numbers = input.split("[,:]");

        // 숫자 변환 및 합계 계산
        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number.trim());
        }

        System.out.println("결과 : " + sum);
    }
}