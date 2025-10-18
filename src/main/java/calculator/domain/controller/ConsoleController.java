package calculator.domain.controller;

import calculator.domain.service.StringCalculatorService;
import calculator.global.io.ConsoleReader;
import calculator.global.io.ConsoleWriter;

public class ConsoleController {
    private final ConsoleReader reader;
    private final ConsoleWriter writer;
    private final StringCalculatorService service;

    public ConsoleController(ConsoleReader reader, ConsoleWriter writer, StringCalculatorService service) {
        this.reader = reader;
        this.writer = writer;
        this.service = service;
    }

    public void run() {
        writer.printPrompt();
        String input = reader.readLine();
        long sum = service.calculate(input);
        writer.printResult(sum);
    }
}
