package calculator;

import java.util.List;

public class CalculatorController {

    public void run() {

        MessagePrinter.printUserInputGuide();

        String userInput = UserInputHandler.getUserInput();

        List<Integer> numbers = InputParser.parseNumbers(userInput);

        int result = Calculator.add(numbers);

        System.out.println("결과 : " + result);
    }
}
