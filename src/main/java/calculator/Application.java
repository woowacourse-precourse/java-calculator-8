package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.NoSuchElementException;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input;

        try {
            input = readLine();
        } catch (NoSuchElementException e) {
            input = "";
        }

        Calculator calculator = new Calculator();

        System.out.println("결과 : " + calculator.getSum(input));
    }
}
