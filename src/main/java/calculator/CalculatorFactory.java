package calculator;

import calculator.controller.CalculatorController;
import calculator.parser.BaseSeparatorParser;
import calculator.parser.CustomSeparatorParser;
import calculator.service.CalculatorService;
import calculator.service.CalculatorSumServiceImpl;
import calculator.service.SplitService;
import calculator.view.ConsoleInput;
import calculator.view.ConsoleOutput;

public class CalculatorFactory {

    private CalculatorFactory () {}

    public static CalculatorController createController() {
        ConsoleInput input = new ConsoleInput();
        ConsoleOutput output = new ConsoleOutput();

        SplitService splitService = new SplitService(
                new BaseSeparatorParser(), 
                new CustomSeparatorParser()
        );

        CalculatorService calculatorService = new CalculatorSumServiceImpl();

        return new CalculatorController(input, splitService, calculatorService, output);
    }
}
