package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String s = Console.readLine(); // 구분자와 양수로 구성된 문자열 입력
        int sum = 0; // 숫자의 합

        if (!s.isEmpty()) { // 빈 문자열이 아닐 시

            char[] words = s.toCharArray(); // 각 문자를 담은 배열
            int num = 0; // 첫 번째 숫자의 값 초기화

            for (char w : words) {
                if (w >= '0' && w <= '9') { // 숫자 추출
                    num *= 10;
                    num += w - '0';
                } else if (w == ',' || w == ':') {  // 쉼표 or 콜론을 기준으로 숫자 분리
                    sum += num;
                    num = 0;
                }
            }
            sum += num;
        }

        System.out.println("결과 : " + sum); // 결과 값 출력
    }
}
