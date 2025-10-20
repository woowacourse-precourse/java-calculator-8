package calculator;
import camp.nextstep.edu.missionutils.Console;
import calculator.StringCalculator;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();           // 한 줄 입력
        int result = StringCalculator.add(input);    // 예외는 전파(잡지 않음)
        System.out.println("결과 : " + result);
    }
}