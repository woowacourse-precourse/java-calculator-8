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
        try {
            int result = calculator.add(input);
            // 계산 결과 출력
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            // 예외를 발생시키면 메시지 출력 후 프로그램 종료
            System.out.println(e.getMessage());
        }


    }
}
