package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class ConsoleHandler {

    private final static String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";
    private final static String OUTPUT_PROMPT = "결과 : ";
    private final InputParser inputParser = new InputParser();
    private final Calculator calculator = new Calculator();

    public void executeConsole() {
        System.out.println(INPUT_PROMPT);
        String input = Console.readLine();
        List<Integer> parsedNumbers = inputParser.parseNumbers(input);
        System.out.println(OUTPUT_PROMPT + calculator.add(parsedNumbers));
    }
}
