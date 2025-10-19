package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        startCalculate();
    }

    // 계산기 콘솔 입출력 담당 메서드
    public static void startCalculate() {

        Calculator calculator = new Calculator();

        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();
        int result = calculator.calculate(input);

        System.out.println("결과 : " + result);
    }
}
