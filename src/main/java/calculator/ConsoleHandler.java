package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class ConsoleHandler {

    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";
    private static final String OUTPUT_PROMPT = "결과 : ";
    private final InputParser inputParser = new InputParser();
    private final Calculator calculator = new Calculator();

    /**
     * 콘솔을 실행한다.
     * <p>실행 시 입력을 요구하는 문구를 출력 후 사용자로부터 입력을 받는다.
     * 사용자의 입력에 따른 값을 계산하여 문구와 함께 출력한다.
     * </p>
     *
     * <p>입력 형식이 잘못된 경우 {@link IllegalArgumentException}이 발생한다.</p>
     */
    public void executeConsole() {
        System.out.println(INPUT_PROMPT);
        String input = Console.readLine();
        List<Integer> parsedNumbers = inputParser.parseNumbers(input);
        System.out.println(OUTPUT_PROMPT + calculator.add(parsedNumbers));
    }
}
