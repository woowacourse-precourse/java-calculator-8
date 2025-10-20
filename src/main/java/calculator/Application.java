package calculator;


import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        // 사용자 입력
        String s= Console.readLine();

        // ","와 ":"로 구분자 지정
        String[] nums = s.split(",|:");
        int result = 0;

        for(int i = 0; i < nums.length; i++){
            result += Integer.parseInt(nums[i]);
        }

        System.out.println("결과 : " + result);
    }

}
