package calculator.input.device;

import calculator.input.metadata.InputMetadata;
import calculator.input.metadata.MetadataExtractor;
import calculator.input.strategy.DelimiterStrategy;
import calculator.output.device.OutputDevice;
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

        InputMetadata metadata = MetadataExtractor.extract(input);
        String cleaned = MetadataExtractor.strip(input);

        ParseContext context;

        if (delimiterStrategy.hasCustomDelimiter(cleaned)) {
            context = delimiterStrategy.parse(cleaned);
            return new ParseContext(context.inputRecord(), context.regexRecord(), metadata);
        }

        context = new ParseContext(new InputRecord(cleaned));
        return new ParseContext(context.inputRecord(), context.regexRecord(), metadata);
    }
}
