package calculator;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        String input = readInput();
        runCalculator(input);
    }

    private static String readInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    private static void runCalculator(String input) {
        try{
            Calculator calculator = new Calculator();
            int result = calculator.calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
