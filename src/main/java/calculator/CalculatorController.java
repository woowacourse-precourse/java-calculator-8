package calculator;

import java.util.List;

public class CalculatorController {

    Calculator calculator = new Calculator();

    public void run() {

        MessagePrinter.printUserInputGuide();

        String userInput = UserInputHandler.getUserInput();

        List<Integer> numbers = InputParser.parseNumbers(userInput);

        int result = calculator.add(numbers);

        System.out.println("결과 : " + result);
    }
}
