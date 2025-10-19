package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        InputHandler inputHandler = new InputHandler();
        List<Integer> numbers = inputHandler.handleInput(input);

        Calculator calculator = new Calculator();
        int sum = calculator.add(numbers);

        OutputHandler outputHandler = new OutputHandler();
        String result = outputHandler.handleResult(sum);
        System.out.println(result);
    }
}
