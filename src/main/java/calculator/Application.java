package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String input = readInput();
        runCalculator(input);
    }

    private static String readInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }

    private static void runCalculator(String input) {
        Calculator calculator = new Calculator();
        int result = calculator.calculate(input);
        System.out.println("결과 : " + result);
    }
}
