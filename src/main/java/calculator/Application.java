package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        Application app = new Application();
        app.run();
    }

    public void run() {
        try {
            System.out.println("덧셈할 문자열을 입력해 주세요.");

            String input = Console.readLine();
            StringAddCalculator calculator = new StringAddCalculator();

            int result = calculator.calculate(input);
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            throw e;
        }
    }
}
