package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static Long add(String input){
        Long sum = 0L;
        String token = "[;,]";
        String[] nums = input.split(token);


    }

    public static void main(String[] args) {
        // 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        //덧셈 계산기 작동
        try{
            Long ans = add(input);
            System.out.println("결과 : "+ans);
        }catch(IllegalArgumentException ignored){}
    }
}
