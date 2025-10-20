package calculator;


import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {
        // 사용자 입력
        String s= Console.readLine();
        // ","와 ":"로 구분자 지정
        String[] nums = s.split(",|:");

        for(int i = 0; i < nums.length; i++){
            System.out.println(nums[i]);
        }
    }
}
