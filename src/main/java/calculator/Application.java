package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // 사용자 커스텀 구분자
        String custom = null;

        // 합 저장 변수
        int sum = 0;

        //문자열 입력 메시지 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // Console을 사용해 사용자 입력 받기
        String userStr = Console.readLine();

        // 커스텀 구분자 확인: 있으면 반환, 없으면 null
        custom = checkCustom(userStr);

        // 사용자 입력 예외 처리
        checkException(userStr,custom);

        // 사용자 입력 문자 합 구하기
        sum = sumStr(userStr,custom);

        //결과 값 출력
        System.out.println("결과 : " + sum);
    }

    // 커스텀 구분자 확인
    private static String checkCustom(String userStr){
        // 커스텀 선언 문자 "//" 체크
        if(userStr.charAt(0) == '/' && userStr.charAt(1) == '/'){
            // 커스텀 종료 문자 "\n" 위치 체크, 없다면 -1 반환. "\n" 줄바꿈으로 인식해서 "\\n"사용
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


    // 사용자 예외 처리
    private static void checkException(String userStr,String custom){
        // userStr에서 구분자 제외 후 저장 배열
        String[] numStr = null;

        // 배열에서 문자열로 합치는 변수
        String strJoin = null;

        // 커스텀 구분자 null 체크
        if(custom == null){
            // null이라면 정해진 기본 구분자[,|:]제외 문자 저장
            numStr = userStr.split("[,:]");
        }else{
            // 커스텀 종료 문자까지 자르고 새 문자열로 문자 저장
            int customEnd = userStr.indexOf("\\n");

            // "\n"까지 자르기 위해 +2
            String newStr = userStr.substring(customEnd + 2);
            numStr = newStr.split(custom + "|,|:");
        }

        // 문자배열 ""구분자로 합치기
        strJoin = String.join("",numStr);

        // 합친 문자열에 숫자만 있는지 확인. 숫자 외 문자 발견시 예외 호출 후 프로그램 종료
        for(int i = 0; i < strJoin.length(); i++){
            char ch = strJoin.charAt(i);

            // 숫자 범위 검사
            if(ch >= '0' && ch <= '9'){
                continue;
            }else{
                throw new IllegalArgumentException();
            }
        }
    }


    //사용자 입력 문자열 합 구하기
    private static int sumStr(String userStr,String custom){
        // userStr에서 구분자 제외 후 저장 배열
        String[] numStr = null;

        //반환 할 변수
        int sum = 0;

        // 커스텀 구분자 null 체크
        if(custom == null){
            // null이라면 정해진 기본 구분자[,|:]제외 문자 저장
            numStr = userStr.split("[,:]");
        }else{
            // 커스텀 종료 문자까지 자르고 새 문자열로 문자 저장
            int customEnd = userStr.indexOf("\\n");

            // "\n"까지 자르기 위해 +2
            String newStr = userStr.substring(customEnd + 2);
            numStr = newStr.split(custom + "|,|:");
        }

        //합 구한 후 반환
        for(String s : numStr){
            int num = Integer.parseInt(s);
            sum += num;
        }

        return sum;
    }
}
