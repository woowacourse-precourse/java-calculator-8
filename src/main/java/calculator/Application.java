package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        // 안내 문구 출력
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 문자열 입력받기
        String input = Console.readLine();

        // 계산 요청
        StringCalculator calculator = new StringCalculator();

        // 예외를 발생시키고 종료하기 위해 try-catch를 제거하고 직접 호출
        int result = calculator.add(input);

        System.out.println("결과 : " + result);


    }
}
