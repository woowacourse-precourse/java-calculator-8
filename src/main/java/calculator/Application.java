package calculator;
import camp.nextstep.edu.missionutils.Console;

/**
 * 문자열 덧셈 계산기 애플리케이션의 진입점
 */
public class Application {

    /**
     * 애플리케이션의 시작점
     *
     * @param args 커맨드 라인 인자
     */
    public static void main(String[] args) {
        startCalculate();
    }

    /**
     * 사용자로부터 문자열을 입력받아 덧셈 계산 결과를 출력
     */
    public static void startCalculate() {

        Calculator calculator = new Calculator();

        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();
        int result = calculator.calculate(input);

        System.out.println("결과 : " + result);
    }
}
