package calculator;

import calculator.io.*;
import calculator.parsing.InputParser;
import calculator.parsing.ParseContext;
import calculator.validation.NumberParser;
import calculator.validation.NumberValidator;

public class Application {
    public static void main(String[] args) {
        OutputDevice outputDevice = new OutputDevice();
        DelimiterStrategy delimiterStrategy = new CompositeDelimiterStrategy(DelimiterStrategyFactory.defaultStrategies());
        InputDevice inputDevice = new InputDevice(outputDevice, delimiterStrategy);

        ParseContext input = inputDevice.readInput();
        NumberValidator numberValidator = new NumberValidator();
        NumberParser numberParser = new NumberParser(numberValidator);
        InputParser parser = new InputParser(input, numberParser);

        int output = parser.parseAndSum();

        outputDevice.printResult(output);
    }
}