package calculator.io;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import camp.nextstep.edu.missionutils.Console;

public class InputDevice {
    private final OutputDevice outputDevice;
    private final DelimiterExtractor delimiterParser;

    public InputDevice(OutputDevice outputDevice) {
        this.outputDevice = outputDevice;
        this.delimiterParser = new DelimiterExtractor();
    }

    public ParseContext readInput() {
        outputDevice.printAdditionGuide();

        String input = Console.readLine();

        if (delimiterParser.hasCustomDelimiter(input)) {
            return delimiterParser.parse(input);
        }

        return new ParseContext(new InputRecord(input));
    }
}
