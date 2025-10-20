package calculator.app;

import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.port.InputPort;
import calculator.port.OutputPort;
import calculator.view.MessageFormatter;

import java.util.regex.Pattern;

public final class CalculatorController {
    private static final Pattern HEADER_ONLY = Pattern.compile("^//.$");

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

        final String first = input.readLine();
        String raw = first;
        if (first != null && HEADER_ONLY.matcher(first).matches()) {
            final String body = input.readLine();
            raw = first + "\n" + (body == null ? "" : body);
        }

        final int sum = calculator.sum(parser.parse(raw));
        output.writeLine(view.formatResult(sum));
    }
}