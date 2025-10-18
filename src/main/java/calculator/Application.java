package calculator;

import java.util.Scanner;

import calculator.controller.CalculatorController;
import calculator.domain.StringAddCalculator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력하세요:");
        String input = scanner.nextLine();

        try{
            StringAddCalculator calculator = new StringAddCalculator();
            int result = calculator.add(input);
            System.out.println("결과:" + result);
        } catch (IllegalArgumentException e){
            System.out.println("[ERROR]");
        }

    }
}
