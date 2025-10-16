package calculator;

import calculator.io.CalculatorIOHandler;

import java.util.List;

public class Calculator {
    public void run() {
        CalculatorIOHandler ioHandler = new CalculatorIOHandler();
        UserInputNumbersParser parser = new UserInputNumbersParser();
        ArithmeticLogicUnit alu = new ArithmeticLogicUnit();

        String userInput = ioHandler.askUserInput();

        List<Integer> integers = parser.parseIntList(userInput);

        int sum = alu.sum(integers);

        ioHandler.showResultOf(sum);
    }
}