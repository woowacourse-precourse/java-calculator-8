package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.StringTokenizer;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        // StringTokenizer를 이용해 문자열을 토큰화
        StringTokenizer tokenizer = new StringTokenizer(str, ":,");

        int sum = 0;

        // 토큰이 남아있을 때 까지 반복
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            int num = Integer.parseInt(token);

            sum += num;
        }

        System.out.println("결과 : " + sum);
    }
}
