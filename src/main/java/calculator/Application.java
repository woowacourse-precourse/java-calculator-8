package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.StringTokenizer;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        // 커스텀 구분자 검사
        String delimiter = ":,";

        if (str.contains("//") && str.contains("\\n")) {
            delimiter += str.charAt(2);
            str = str.substring(5);
        }

        // StringTokenizer를 이용해 문자열을 토큰화
        StringTokenizer tokenizer = new StringTokenizer(str, delimiter);

        int sum = 0;

        // 토큰이 남아있을 때 까지 반복
        while (tokenizer.hasMoreTokens()) {
            int num = Integer.parseInt(tokenizer.nextToken());
            sum += num;
        }

        System.out.println("결과 : " + sum);
    }
}
