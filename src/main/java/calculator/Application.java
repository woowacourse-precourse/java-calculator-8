package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = Console.readLine();
    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()){
            return 0;
        }

        String[] numbers = Delimiter(input);
        return sum(numbers);
    }
}
