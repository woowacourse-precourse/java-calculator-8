package calculator;

import calculator.domain.Calculator;
import calculator.validator.InputValidator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String userInput = Console.readLine();
        Calculator calculator = new Calculator();
        InputValidator.validateUserInput(userInput, calculator.getDelimiterList());

        String numbersInput;
        if (userInput.contains("\\n")) {
            String customDelimiterInput = userInput.split("\\\\n")[0];
            numbersInput = userInput.split("\\\\n")[1];
            calculator.addDelimiter(customDelimiterInput);
        } else {
            numbersInput = userInput;
        }

        int result = calculator.sum(numbersInput);
        System.out.println("결과 : " + result);
    }
}
