package calculator.userInterface;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class Interface {

    public String input() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input;
        try {
            input = Console.readLine();
        } catch (NoSuchElementException e) {
            return "0";
        }
        if (input.isEmpty()) {
            return "0";
        }
        return input;
    }

    public void output(int sum) {
        System.out.println("결과 : " + sum);
    }
}
