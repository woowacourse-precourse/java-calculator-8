package calculator.application;

import calculator.config.AppConfig;
import calculator.domain.Parser;

public class CalculateApplication {

    private final Printer printer;
    private final Reader reader;

    public CalculateApplication(AppConfig appConfig) {
        this.printer = appConfig.printer();
        this.reader = appConfig.reader();
    }

    public void run() {
        printer.print("덧셈할 문자열을 입력해 주세요.");
        String parsingTarget = reader.read();
        Parser parser = makeParsers(parsingTarget);
    }

    private Parser makeParsers(String parsingTarget) {
        Parser parser = new Parser();
        parser.addCustomParser(parsingTarget);
        return parser;
    }
}
