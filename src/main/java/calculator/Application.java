package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();
        Calculator calculator = new Calculator();
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        List<Integer> numbers = inputHandler.handleInput(input);
        int result = calculator.add(numbers);
        System.out.printf("결과 : %d", result);
    }
}
