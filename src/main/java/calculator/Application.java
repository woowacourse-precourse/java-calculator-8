package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // Console을 사용해 사용자 입력 받기
        String userStr = Console.readLine();

        // 사용자 커스텀 구분자
        String custom = null;

        // 커스텀 구분자 확인: 있으면 반환, 없으면 null
        custom = checkCustom(userStr);

        // System.out.println("디버그용 : " + custom);
    }

    // 커스텀 구분자 확인
    private static String checkCustom(String userStr){
        // 커스텀 선언 문자 "//" 체크
        if(userStr.charAt(0) == '/' && userStr.charAt(1) == '/'){
            // 커스텀 종료 문자 "\n" 위치 체크, 없다면 -1 반환.
            // "\n" 줄바꿈으로 인식해서 "\\n"사용
            int customEnd = userStr.indexOf("\\n");

            // "\n"없다면 예외 실행 후 프로그램 종료
            if(customEnd == -1){
                throw new IllegalArgumentException();
            }else {
                // substring()사용하여 커스텀 구분자 반환
                return userStr.substring(2, customEnd);
            }
        }else{
            // 커스텀 선언 문자 없다면 null
            return null;
        }
    }

}
