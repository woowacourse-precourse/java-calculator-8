package calculator;

import calculator.controller.CalculatorController;
import calculator.controller.CalculatorControllerV1;
import calculator.converter.CalculatorConverter;
import calculator.converter.StringToNumbersConverter;
import calculator.inputhandler.ConsoleInputHandler;
import calculator.inputhandler.InputHandler;
import calculator.outputhandler.ConsoleOutputHandler;
import calculator.outputhandler.OutputHandler;
import calculator.service.CalculatorService;
import calculator.service.CalculatorServiceV1;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        InputHandler consoleInputHandler = new ConsoleInputHandler();
        OutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        CalculatorConverter calculatorConverter = new StringToNumbersConverter();
        CalculatorService calculatorService = new CalculatorServiceV1();
        CalculatorController calculatorController = new CalculatorControllerV1(calculatorService);

        String input = consoleInputHandler.getInput();
        List<Number> numbers = calculatorConverter.convert(input);
        Number result = calculatorController.getCalculateResult(numbers);
        consoleOutputHandler.response("결과 : " + result);
    }
}
