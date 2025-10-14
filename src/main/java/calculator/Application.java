package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    private static void calculator(String s) {
        int sum = 0;
        String [] tokens = s.split("[^0-9-]+"); // 정규표현식으로 숫자 토큰 추출

        for(String token : tokens) {
            if(token.isEmpty()) continue;

            int num  = Integer.parseInt(token);

            if(num<0){ // 음수인 경우 예외처리
                throw new IllegalArgumentException();
            }
            sum += num;
        }
        System.out.println("결과 : " + sum);
    }
    public static void main(String[] args) {
        // 문자열 읽기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String s = Console.readLine();
        calculator(s);
    }
}
