package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s= Console.readLine();
        int sum=0;

        //구분자를 기준으로 문자열 나누어 배열에 저장
        String[] arr=s.split(",|:");

        System.out.println("결과 : "+sum);
    }
}
