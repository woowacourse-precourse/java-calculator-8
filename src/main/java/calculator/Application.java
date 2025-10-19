package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // 문자열 계산기 인스턴스 생성
        StringCalculator stringCalculator = new StringCalculator();

        // 사용자 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 계산 수행 및 결과 출력
        int result = stringCalculator.calculate(input);
        System.out.println("결과 : " + result);
    }
}
