package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * Woowa-pre-course week 1. Java-calculator-8.
 */
public class Application {
    /**
     * main logic run.
     */
    public static int run(String userInput) {
        Data inputData = new Data(userInput, ",:", null);

        // 2. inputData -> parsing... -> parseData
        Data parseData = ParseInput.run(inputData);

        // 3. parseData -> calculating... -> return
        return StringCalculator.run(parseData);
    }

    /**
     * main.
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String userInput = Console.readLine();
        System.out.println("결과 : " + Application.run(userInput));

        // Tester tester = new Tester(); tester.run();
    }
}
