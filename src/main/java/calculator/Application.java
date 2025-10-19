package calculator;

import calculator.io.InputDevice;
import calculator.io.OutputDevice;
import calculator.parsing.InputParser;
import calculator.parsing.ParseContext;

public class Application {
    public static void main(String[] args) {
        OutputDevice outputDevice = new OutputDevice();
        InputDevice inputDevice = new InputDevice(outputDevice);

        ParseContext input = inputDevice.readInput();
        InputParser parser = new InputParser(input);

        int output = parser.parseAndSum();

        outputDevice.printResult(output);
    }
}