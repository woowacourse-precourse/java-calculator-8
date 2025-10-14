package calculator;
import camp.nextstep.edu.missionutils.Console;

/*
Custom TC
//q
1q2q3q4q
(//q\n1q2q3q4q)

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
        /*
         * 주요 고려해해야 할 사항
         * 1. 커스텀 구분자가 여러 글자인 경우(미션에서 문자열이 아니라 문자임을 명시함) 에러
         * 2. 커스텀 구분자가 숫자인 문자의 경우(커스텀 구분자가 1인 경우 111111111은 어디가 숫자고 어디가 구분자인지 구분 불가능)
         * 3. 연속된 숫자의 처리에 대한 언급이 별도로 없음. 또한, 숫자 구분자 숫자 구분자 이렇게 온다는 명시도 없으므로
         *      일단 숫자가 연속하면 하나의 수로 생각하고 처리하도록 로직 구성. (보편적 계산기)
         * 4. 구분자 사이가 비어있는 경우(연속된 구분자)의 경우 0이라 가정하고 로직 구성 ,1,2, -> 3 ,,, -> 0
         * 5. 계산식 내에 숫자와 기본 구분자, 커스텀 구분자를 제외한 글자가 있는 경우 계산식 내 이상값 존재하므로 에러
         */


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
            if (userInput.length() != 3) throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 커스텀 구분자 길이 오류 : "+userInput);
            customSperator = userInput.charAt(2);
            if (Character.isDigit(customSperator)) throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 커스텀 구분자 숫자 오류 : "+userInput);
            userInput = Console.readLine();
        }

        // 계산 수행
        for (char ch : userInput.toCharArray()) {
            if (ch==':' || ch==',' || ch==customSperator) {
                result += tempNumber;
                tempNumber=0;
            }
            else if (Character.isDigit(ch)) {
                tempNumber=tempNumber*10+(ch-'0');
            }
            else{
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다. 계산식 내 이상값 존재 : "+ch);
            }
        }
        result+=tempNumber;
        System.out.println("결과 : "+result);
    }
}