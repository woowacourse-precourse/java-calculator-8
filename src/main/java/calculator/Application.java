package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        // 사용자 입력
        String s= Console.readLine();

        // 정규표현식 지정
        String regex = null;
        String customDelimiter = "";

        // 커스텀 구분자 입력되었는지 확인
        if (s.startsWith("//")){
            int endIdx = s.indexOf("\n"); // 커스텀 구분자 지정 마지막 부분의 인덱스

            if(endIdx > 2){ // "//;\n"의 형식이 맞는지 확인
                customDelimiter = s.substring(2, endIdx);
                regex = ",|:|" + customDelimiter;
                s = s.substring(endIdx + 1); // 커스텀 문자 입력 부분 제외하고 원본 문자열 변경
            }else {
                throw new IllegalArgumentException();
            }
        }else{ // 없을경우 구분자는 ","와 ":"로만
            regex = ",|:";
        }

        String[] nums = s.split(regex);
        int result = 0;

        for(int i = 0; i < nums.length; i++){
            try{
                int number = Integer.parseInt(nums[i]);
                if (number < 0) { // 음수일시 에러 발생
                    throw new IllegalArgumentException();
                }
                result += number;
            }catch(Exception e) { // 숫자안에 문자열 포함된 경우 에러 발생
                throw new IllegalArgumentException();
            }
        }

        System.out.println("결과 : " + result);
    }

}
