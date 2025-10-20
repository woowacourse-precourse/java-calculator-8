package calculator;

import calculator.input.device.InputDevice;
import calculator.input.strategy.CompositeDelimiterStrategy;
import calculator.input.strategy.DelimiterStrategy;
import calculator.input.strategy.DelimiterStrategyFactory;
import calculator.output.OutputDevice;
import calculator.parsing.InputParser;
import calculator.parsing.ParseContext;
import calculator.validation.NumberParser;
import calculator.validation.NumberValidator;

public class Application {
    public static void main(String[] args) {
        OutputDevice outputDevice = new OutputDevice();

        DelimiterStrategy delimiterStrategy = new CompositeDelimiterStrategy(
                DelimiterStrategyFactory.defaultStrategies());
        InputDevice inputDevice = new InputDevice(outputDevice, delimiterStrategy);

        ParseContext input = inputDevice.readInput();

        NumberValidator numberValidator = new NumberValidator();
        NumberParser numberParser = new NumberParser(numberValidator);

        InputParser parser = new InputParser(input, numberParser);

        int output = parser.parseAndCompute();

        outputDevice.printResult(output);
    }
}