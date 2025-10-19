package calculator;

import calculator.controller.CalculatorController;
import calculator.converter.StringToNumbersConverter;
import calculator.inputhandler.ConsoleInputHandler;
import calculator.outputhandler.ConsoleOutputHandler;
import calculator.service.CalculatorService;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        StringToNumbersConverter stringToNumbersConverter = new StringToNumbersConverter();
        CalculatorService calculatorService = new CalculatorService();
        CalculatorController calculatorController = new CalculatorController(calculatorService);

        try {
            String input = consoleInputHandler.getInput();
            List<Long> numbers = stringToNumbersConverter.convert(input);
            Long result = calculatorController.getCalculateResult(numbers);
            consoleOutputHandler.response("결과 : " + result);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
