package calculator;

import calculator.validator.InputValidator;
import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        List<Character> delimiter = initDelimiter();
        String userInput = Console.readLine();
        InputValidator.validateUserInput(userInput, delimiter);


    }

    private static List<Character> initDelimiter() {
        List<Character> delimiter = new ArrayList<>();
        delimiter.add(',');
        delimiter.add(':');
        return delimiter;
    }
}
