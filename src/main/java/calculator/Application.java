package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        //입력 요청 메시지
        System.out.println("Enter numbers to add: ");

        //입력 받기
        String input = Console.readLine();

        //덧셈 계산
        int result = stringAdder(input);


        //확인용(임시)
        System.out.println("Result: " + result);

    }

    // 입력값 처리 + 덧셈 계산
    private static int stringAdder(String input) {
        //기능 1: 빈 문자열이면 0 반환
        if (input.isEmpty()) {
            return 0;
        } else {
            //기본 구분자: 쉼표(,) or 콜론(:)
            String[] tokens = input.split(",|:");

            int sum = 0;
            for (String t : tokens) {

                sum += Integer.parseInt(t);

            }

            return sum;
        }
    }
}
