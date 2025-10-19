package calculator;

import calculator.io.CalculatorIOHandler;
import calculator.operation.ArithmeticLogicUnit;
import calculator.util.NumberValidator;
import calculator.util.UserInputNumbersParser;

import java.util.List;

public class Calculator {
    public void run() {
        CalculatorIOHandler ioHandler = new CalculatorIOHandler();
        NumberValidator numberValidator = new NumberValidator();
        UserInputNumbersParser parser = new UserInputNumbersParser(numberValidator);
        ArithmeticLogicUnit alu = new ArithmeticLogicUnit();

        String userInput = ioHandler.askUserInput();

        List<Integer> integers = parser.parse(userInput);

        int sum = alu.sum(integers);

        ioHandler.showResultOf(sum);
    }
}