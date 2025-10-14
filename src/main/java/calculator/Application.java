package calculator;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 전처리

        // 입력 구현
        Scanner sc = new Scanner(System.in);


        // 변수 정의
        String userInput; // 사용자 입력을 저장할 변수
        String[] userInputSplit; // 커스텀 구분자를 위해 문자열을 쪼개서 넣어줄 배열
        int result = 0; // 결과를 저장할 변수
        char customSperator=':'; // custom 구분자를 저장할 변수
        int tempNumber=0; // 중간중간 분리된 값들을 저장할 변수

        // 로직 구현

        // 출력 양식에 맞게 문자 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 사용자 입력
        userInput = sc.nextLine();

        // 커스텀 구분자 계산
        if (userInput.startsWith("//")) {
            userInputSplit=userInput.split("\n");
            if (userInputSplit.length > 2) throw new IllegalArgumentException("올바르지 않은 입력 형식입니다.");
            customSperator = userInputSplit[0].charAt(2);
            userInput = userInputSplit[1];
        }

        for (char ch : userInput.toCharArray()) {
            if ("1234567890".contains(String.valueOf(ch))) {
                tempNumber=tempNumber*10+(ch-'0');
            }
            else if (ch==':' || ch==',' || ch==customSperator) {
                result += tempNumber;
                tempNumber=0;
            }
            else{
                throw new IllegalArgumentException("올바르지 않은 입력 형식입니다.");
            }
        }
        result+=tempNumber;
        System.out.println("결과 : "+result);
    }
}
