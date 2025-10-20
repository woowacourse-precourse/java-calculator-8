package calculator;

import java.util.Scanner;

//입출력담당
public class Application {
    public static void main(String[] args) {

        StringValidator validator = new StringValidator();
        StringFilter filter = new StringFilter();
        Calculator calculator = new Calculator(validator, filter);


        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = scanner.nextLine();

        try {
            int result = calculator.add(input);

            System.out.println("결과: " + result);

        } catch (IllegalArgumentException e) {

            System.out.println("오류: " + e.getMessage());

        } //사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.
    }
}
