package calculator.input.device;

import calculator.input.strategy.DelimiterStrategy;
import calculator.output.OutputDevice;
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

        return createParseContext(input);
    }

    private ParseContext createParseContext(String input) {
        return buildContext(input);
    }

    private ParseContext buildContext(String cleaned) {
        if (delimiterStrategy.hasCustomDelimiter(cleaned)) {
            ParseContext ctx = delimiterStrategy.parse(cleaned);
            return new ParseContext(ctx.inputRecord(), ctx.regexRecord());
        }
        return new ParseContext(new InputRecord(cleaned));
    }
}
