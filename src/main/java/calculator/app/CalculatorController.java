package calculator.app;

import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.port.InputPort;
import calculator.port.OutputPort;
import calculator.view.MessageFormatter;

public final class CalculatorController {
    private final InputPort input;
    private final OutputPort output;
    private final StringParser parser;
    private final StringAddCalculator calculator;
    private final MessageFormatter view;

    public CalculatorController(InputPort input, OutputPort output,
                                StringParser parser, StringAddCalculator calculator,
                                MessageFormatter view) {
        this.input = input;
        this.output = output;
        this.parser = parser;
        this.calculator = calculator;
        this.view = view;
    }

    public void run() {
        output.writeLine(view.promptForExpression());

        final String line = input.readLine();
        if (line == null) return;

        final String normalized = line.replace("\\n", "\n");

        final int sum = calculator.sum(parser.parse(normalized));
        output.writeLine(view.formatResult(sum));
    }
}