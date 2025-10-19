package calculator.io;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import camp.nextstep.edu.missionutils.Console;

public class InputDevice {
    private final OutputDevice outputDevice;
    private final DelimiterStrategy delimiterStrategy;

    public InputDevice(OutputDevice outputDevice, DelimiterStrategy delimiterStrategy) {
        this.outputDevice = outputDevice;
        this.delimiterStrategy = delimiterStrategy;
    }

    public ParseContext readInput() {
        outputDevice.printAdditionGuide();

        String input = Console.readLine();

        if (delimiterStrategy.hasCustomDelimiter(input)) {
            return delimiterStrategy.parse(input);
        }

        return new ParseContext(new InputRecord(input));
    }
}
