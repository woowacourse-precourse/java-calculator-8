package calculator;

import java.util.List;

public class CalculatorController {

    public void run() {

        MessagePrinter.printUserInputGuide();

        String userInput = UserInputHandler.getUserInput();

        List<Integer> numbers = InputParser.parseNumbers(userInput);

        System.out.println(numbers);
    }
}
