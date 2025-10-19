package calculator;

import calculator.app.CalculatorService;
import calculator.format.ResultFormatter;
import calculator.common.Result;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_PROMPT = "덧셈할 문자열을 입력해 주세요.";

    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        CalculatorService calculatorService = appConfig.calculatorService();
        ResultFormatter resultFormatter = appConfig.resultFormatter();
        
        printInputPrompt();
        String input = Console.readLine();
        
        Result result = calculatorService.calculate(input);
        
        printResult(result, resultFormatter);
    }

    private static void printInputPrompt() {
        System.out.println(INPUT_PROMPT);
    }

    private static void printResult(Result result, ResultFormatter formatter) {
        System.out.println(formatter.format(result));
    }
}
