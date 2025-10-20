package calculator;

import calculator.domain.Calculator;
import calculator.validator.InputValidator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String userInput = Console.readLine();
        Calculator calculator = new Calculator();

        InputValidator.validateUserInput(userInput);

        String numbersInput;
        if (userInput.contains("\\n")) {
            calculator.addDelimiter(userInput.split("\\\\n")[0]);
            numbersInput = userInput.split("\\\\n")[1];
        } else {
            numbersInput = userInput;
        }

        int result = calculator.sum(numbersInput);
        System.out.println("결과 : " + result);
    }
}
