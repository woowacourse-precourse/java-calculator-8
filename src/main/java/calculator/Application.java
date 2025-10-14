package calculator;
import camp.nextstep.edu.missionutils.Console;

/*
Custom TC
//q
1q2q3q4q

out
결과 : 10

in
12,34,56,78,90

out
결과 : 270
 */

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 변수 정의
        String userInput; // 사용자 입력을 저장할 변수
        int result = 0; // 결과를 저장할 변수
        char customSperator=':'; // custom 구분자를 저장할 변수
        int tempNumber=0; // 중간중간 분리된 값들을 저장할 변수

        // 로직 구현
        // 출력 양식에 맞게 문자 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        // 사용자 입력
        userInput = Console.readLine();
        
        // 커스텀 구분자 계산
        if (userInput.startsWith("//")) {
            System.out.println("커스텀 구분자 시작"+userInput);
            if (userInput.length() != 3) throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 커스텀 구분자 길이 오류"+userInput);
            customSperator = userInput.charAt(2);
            userInput = Console.readLine();
        }

        // 계산 수행
        for (char ch : userInput.toCharArray()) {
            if (ch==':' || ch==',' || ch==customSperator) {
                result += tempNumber;
                tempNumber=0;
            }
            else if ("1234567890".contains(String.valueOf(ch))) {
                tempNumber=tempNumber*10+(ch-'0');
            }
            else{
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 계산식 내 이상값 존재");
            }
        }
        result+=tempNumber;
        System.out.println("결과 : "+result);
    }
}