package calculator;

import calculator.io.DelimiterExtractor;
import calculator.io.DelimiterStrategy;
import calculator.io.InputDevice;
import calculator.io.OutputDevice;
import calculator.parsing.InputParser;
import calculator.parsing.ParseContext;
import calculator.validation.NumberParser;
import calculator.validation.NumberValidator;

public class Application {
    public static void main(String[] args) {
        OutputDevice outputDevice = new OutputDevice();
        DelimiterStrategy delimiterStrategy = new DelimiterExtractor();
        InputDevice inputDevice = new InputDevice(outputDevice, delimiterStrategy);

        ParseContext input = inputDevice.readInput();
        NumberValidator numberValidator = new NumberValidator();
        NumberParser numberParser = new NumberParser(numberValidator);
        InputParser parser = new InputParser(input, numberParser);

        int output = parser.parseAndSum();

        outputDevice.printResult(output);
    }
}