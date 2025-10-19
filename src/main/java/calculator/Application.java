package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

/**
 * Woowa-pre-course week 1. Java-calculator-8.
 */
public class Application {
    /**
     * main logic run.
     */
    public static int run(String userInput) {
        Data initData = new Data(
                new InputString(userInput),
                new DelimiterString(",:"),
                new OperandList(List.of())
        );

        // 1. inputData -> parsing... -> parseData
        Data parseData = ParseInput.run(initData);

        // 2. parseData -> calculating... -> return result
        return StringCalculator.run(parseData);
    }

    /**
     * main.
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String userInput = Console.readLine();
        System.out.println("결과 : " + Application.run(userInput));
    }
}
