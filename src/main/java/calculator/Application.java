package main.java.calculator;

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringCalculator calculator = new StringCalculator();

        System.out.println("=== 문자열 계산기 ===");
        System.out.println("사용법:");
        System.out.println("1. 기본 구분자: 쉼표(,) 또는 콜론(:)");
        System.out.println("   예: 1,2,3 또는 1:2:3");
        System.out.println("2. 커스텀 구분자: //[구분자]\\n[숫자들]");
        System.out.println("   예: //;\\n1;2;3");
        System.out.println();

        try {
            System.out.print("계산할 문자열을 입력하세요: ");
            String input = scanner.nextLine();

            int result = calculator.add(input);
            System.out.println("결과: " + result);

        } catch (IllegalArgumentException e) {
            System.err.println("오류 발생: " + e.getMessage());
            System.err.println("애플리케이션을 종료합니다.");
            System.exit(1);
        } finally {
            scanner.close();
        }
    }
}