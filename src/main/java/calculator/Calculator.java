package calculator;

public class Calculator {
    public Sum add(String input) {
        Sum sum = new Sum(0L);
        //구분자
        String token = "[;,]";

        //커스텀 구분자 탐색
        

        //문자열에서 숫자만 분리하기
        String[] nums = input.split(token);

        return sum;
    }
}
