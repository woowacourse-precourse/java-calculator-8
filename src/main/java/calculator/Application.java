package calculator;
import camp.nextstep.edu.missionutils.Console;
import calculator.StringCalculator;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = 0;

        try {
            result = StringCalculator.add(input);
        } catch (UnsupportedOperationException e) {
            // 임시 구현 단계: 빈 입력만 0, 그 외는 아직 미구현
            result = 0;
        }

        System.out.println("결과 : " + result);
    }
}